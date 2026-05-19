package com.jcwhmn.processor;

import com.jcwhmn.annotations.EnumFormat;
import com.jcwhmn.annotations.FieldMapping;
import com.jcwhmn.annotations.IgnoreField;
import com.jcwhmn.annotations.TypeConverter;
import com.jcwhmn.converters.ConverterRegistry;
import javax.annotation.processing.ProcessingEnvironment;
import javax.lang.model.element.AnnotationMirror;
import javax.lang.model.element.AnnotationValue;
import javax.lang.model.element.Element;
import javax.lang.model.element.ElementKind;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.Modifier;
import javax.lang.model.element.TypeElement;
import javax.lang.model.element.VariableElement;
import javax.lang.model.type.DeclaredType;
import javax.lang.model.type.TypeMirror;
import javax.lang.model.util.Elements;
import javax.lang.model.util.Types;
import javax.tools.Diagnostic;
import javax.tools.JavaFileObject;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class MapperCodeGenerator {
    private final ProcessingEnvironment processingEnv;
    private final Types typeUtils;
    private final Elements elementUtils;
    private final ConverterRegistry converterRegistry;

    public MapperCodeGenerator(ProcessingEnvironment processingEnv) {
        this.processingEnv = processingEnv;
        this.typeUtils = processingEnv.getTypeUtils();
        this.elementUtils = processingEnv.getElementUtils();
        this.converterRegistry = new ConverterRegistry();
    }

    public void generate(MapperInfo mapperInfo) throws IOException {
        String className = mapperInfo.getEffectiveConverterName();
        String packageName = mapperInfo.getEffectiveConverterPackage();
        processingEnv.getMessager().printMessage(Diagnostic.Kind.NOTE, "Generating converter: " + packageName + "." + className);
        JavaFileObject sourceFile = processingEnv.getFiler().createSourceFile(packageName + "." + className);
        try (PrintWriter writer = new PrintWriter(sourceFile.openWriter())) {
            writePackage(writer, packageName);
            writeClassDeclaration(writer, className, mapperInfo);
            List<FieldInfo> targetFields = collectFields(mapperInfo.getAnnotatedElement());
            List<FieldInfo> sourceFields = collectFields(mapperInfo.getSourceEntityElement());
            if (mapperInfo.needsFromMethod()) writeFromMethod(writer, mapperInfo, targetFields, sourceFields);
            if (mapperInfo.needsToMethod()) writeToMethod(writer, mapperInfo, targetFields, sourceFields);
            writer.println("}");
        }
        processingEnv.getMessager().printMessage(Diagnostic.Kind.NOTE, "Successfully generated: " + packageName + "." + className);
    }

    private void writePackage(PrintWriter writer, String packageName) {
        if (packageName != null && !packageName.isEmpty()) {
            writer.println("package " + packageName + ";");
            writer.println();
        }
    }

    private void writeClassDeclaration(PrintWriter writer, String className, MapperInfo mapperInfo) {
        writer.println("/** Auto-generated mapper for " + mapperInfo.getAnnotatedClassName() + " */");
        writer.println("public class " + className + " {");
        writer.println();
    }

    private void writeFromMethod(PrintWriter writer, MapperInfo mapperInfo, List<FieldInfo> targetFields, List<FieldInfo> sourceFields) {
        String src = mapperInfo.getSourceEntitySimpleName();
        String tgt = mapperInfo.getAnnotatedSimpleName();
        String param = Character.toLowerCase(src.charAt(0)) + src.substring(1);
        writer.println("    public " + tgt + " to" + tgt + "(" + src + " " + param + ") {");
        writer.println("        if (" + param + " == null) return null;");
        writer.println("        " + tgt + " target = new " + tgt + "();");
        for (FieldInfo tf : targetFields) {
            if (tf.isIgnored()) continue;
            MatchResult mr = findMatchingSourceField(tf, sourceFields);
            if (mr.fieldName == null) {
                processingEnv.getMessager().printMessage(Diagnostic.Kind.WARNING, "No matching source field for: " + tf.getFieldName());
                continue;
            }
            String setter = "set" + capitalize(tf.getFieldName());
            String sourceExpression = buildGetterExpression(param, tf.getMappedSourceName());
            if (tf.hasConverter()) {
                writer.println("        target." + setter + "(" + getSimpleName(tf.getConverterClassName()) + ".convert(" + sourceExpression + "));");
            } else if (tf.hasDateFormat() || tf.hasNumberFormat() || tf.hasEnumFormat()) {
                String convertedValue = buildFormattedExpression(sourceExpression, mr.sourceField.getFieldType(), tf, true);
                if (convertedValue != null) {
                    writer.println("        target." + setter + "(" + convertedValue + ");");
                } else {
                    processingEnv.getMessager().printMessage(Diagnostic.Kind.WARNING, "Skipping " + tf.getFieldName() + " due to unsupported format");
                    continue;
                }
            } else if (!mr.typesAssignable) {
                TypeConverter converter = findAutoConverter(mr.sourceField.getFieldType(), tf.getFieldType());
                if (converter != null) {
                    String convertedValue = converter.convertExpression(sourceExpression, getRawType(mr.sourceField.getFieldType()), getRawType(tf.getFieldType()));
                    writer.println("        target." + setter + "(" + convertedValue + ");");
                } else {
                    processingEnv.getMessager().printMessage(Diagnostic.Kind.WARNING, "Skipping " + tf.getFieldName() + " due to type mismatch and no suitable converter");
                    continue;
                }
            } else {
                writer.println("        target." + setter + "(" + sourceExpression + ");");
            }
        }
        writer.println("        return target;");
        writer.println("    }");
        writer.println();
    }

    private void writeToMethod(PrintWriter writer, MapperInfo mapperInfo, List<FieldInfo> targetFields, List<FieldInfo> sourceFields) {
        String src = mapperInfo.getAnnotatedSimpleName();
        String tgt = mapperInfo.getSourceEntitySimpleName();
        String param = Character.toLowerCase(src.charAt(0)) + src.substring(1);
        writer.println("    public " + tgt + " toEntity(" + src + " " + param + ") {");
        writer.println("        if (" + param + " == null) return null;");
        writer.println("        " + tgt + " target = new " + tgt + "();");
        for (FieldInfo tf : targetFields) {
            if (tf.isIgnored()) continue;
            FieldInfo ef = findSourceFieldByName(sourceFields, tf.getMappedSourceName());
            if (ef == null) {
                processingEnv.getMessager().printMessage(Diagnostic.Kind.WARNING, "No matching entity field for: " + tf.getMappedSourceName());
                continue;
            }
            String getter = "get" + capitalize(tf.getFieldName());
            String setter = "set" + capitalize(tf.getMappedSourceName());
            String sourceExpression = param + "." + getter + "()";
            if (tf.hasConverter()) {
                writer.println("        target." + setter + "(" + getSimpleName(tf.getConverterClassName()) + ".reverse(" + sourceExpression + "));");
            } else if (tf.hasDateFormat() || tf.hasNumberFormat() || tf.hasEnumFormat()) {
                String convertedValue = buildFormattedExpression(sourceExpression, ef.getFieldType(), tf, false);
                if (convertedValue != null) {
                    writer.println("        target." + setter + "(" + convertedValue + ");");
                } else {
                    processingEnv.getMessager().printMessage(Diagnostic.Kind.WARNING, "Skipping " + tf.getFieldName() + " due to unsupported format");
                    continue;
                }
            } else if (!typeUtils.isAssignable(ef.getFieldType(), tf.getFieldType())) {
                TypeConverter converter = findAutoConverter(ef.getFieldType(), tf.getFieldType());
                if (converter != null) {
                    String convertedValue = converter.reverseExpression(sourceExpression, getRawType(ef.getFieldType()), getRawType(tf.getFieldType()));
                    writer.println("        target." + setter + "(" + convertedValue + ");");
                } else {
                    processingEnv.getMessager().printMessage(Diagnostic.Kind.WARNING, "Skipping " + tf.getFieldName() + " due to type mismatch and no suitable converter");
                    continue;
                }
            } else {
                writer.println("        target." + setter + "(" + sourceExpression + ");");
            }
        }
        writer.println("        return target;");
        writer.println("    }");
    }

    private String buildFormattedExpression(String sourceExpression, TypeMirror sourceType, FieldInfo targetField, boolean isForward) {
        if (targetField.hasDateFormat()) {
            String pattern = targetField.getDateFormat();
            Class<?> rawType = getRawType(sourceType);
            if (isForward) {
                if (java.time.LocalDateTime.class.equals(rawType)) {
                    return sourceExpression + " != null ? " + sourceExpression + ".format(DateTimeFormatter.ofPattern(\"" + pattern + "\")) : null";
                } else if (java.time.LocalDate.class.equals(rawType)) {
                    return sourceExpression + " != null ? " + sourceExpression + ".format(DateTimeFormatter.ofPattern(\"" + pattern + "\")) : null";
                } else if (java.util.Date.class.equals(rawType)) {
                    return sourceExpression + " != null ? new java.text.SimpleDateFormat(\"" + pattern + "\").format(" + sourceExpression + ") : null";
                }
            } else {
                if (java.time.LocalDateTime.class.equals(rawType)) {
                    return sourceExpression + " != null ? java.time.LocalDateTime.parse(" + sourceExpression + ", DateTimeFormatter.ofPattern(\"" + pattern + "\")) : null";
                } else if (java.time.LocalDate.class.equals(rawType)) {
                    return sourceExpression + " != null ? java.time.LocalDate.parse(" + sourceExpression + ", DateTimeFormatter.ofPattern(\"" + pattern + "\")) : null";
                } else if (java.util.Date.class.equals(rawType)) {
                    return sourceExpression + " != null ? new java.text.SimpleDateFormat(\"" + pattern + "\").parse(" + sourceExpression + ") : null";
                }
            }
        } else if (targetField.hasNumberFormat()) {
            String pattern = targetField.getNumberFormat();
            Class<?> rawType = getRawType(sourceType);
            if (isForward) {
                if (Number.class.isAssignableFrom(rawType) || rawType.isPrimitive()) {
                    return sourceExpression + " != null ? new java.text.DecimalFormat(\"" + pattern + "\").format(" + sourceExpression + ") : null";
                }
            } else {
                if (Number.class.isAssignableFrom(rawType) || rawType.isPrimitive()) {
                    return sourceExpression + " != null ? new java.text.DecimalFormat(\"" + pattern + "\").parse(" + sourceExpression + ") : null";
                }
            }
        } else if (targetField.hasEnumFormat()) {
            EnumFormat ef = targetField.getEnumFormat();
            Class<?> rawType = getRawType(sourceType);
            if (rawType != null && rawType.isEnum()) {
                if (isForward) {
                    if (ef == EnumFormat.ORDINAL) {
                        return sourceExpression + " != null ? ((Enum)" + sourceExpression + ").ordinal() : null";
                    } else {
                        return sourceExpression + " != null ? ((Enum)" + sourceExpression + ").name() : null";
                    }
                } else {
                    if (ef == EnumFormat.ORDINAL) {
                        return sourceExpression + " != null ? " + rawType.getName() + ".values()[" + sourceExpression + "] : null";
                    } else {
                        return sourceExpression + " != null ? Enum.valueOf((Class<Enum>)" + rawType.getName() + ".class, " + sourceExpression + ") : null";
                    }
                }
            }
        }
        return null;
    }

    private List<FieldInfo> collectFields(TypeElement typeElement) {
        List<FieldInfo> fields = new ArrayList<>();
        for (Element e : typeElement.getEnclosedElements()) {
            if (e.getKind() != ElementKind.FIELD) continue;
            VariableElement ve = (VariableElement) e;
            if (ve.getModifiers().contains(Modifier.STATIC) || ve.getModifiers().contains(Modifier.FINAL)) continue;
            String fn = ve.getSimpleName().toString();
            TypeMirror ft = ve.asType();
            if (ve.getAnnotation(IgnoreField.class) != null) {
                fields.add(new FieldInfo(fn, ft, ve, fn, true));
                continue;
            }
            String mapped = fn;
            String converter = null;
            String dateFormat = "";
            String numberFormat = "";
            EnumFormat enumFormat = EnumFormat.NAME;
            FieldMapping fm = ve.getAnnotation(FieldMapping.class);
            if (fm != null) {
                if (!fm.source().isEmpty()) mapped = fm.source();
                converter = extractConverterClassName(ve);
                dateFormat = fm.dateFormat();
                numberFormat = fm.numberFormat();
                enumFormat = fm.enumFormat();
            }
            fields.add(new FieldInfo(fn, ft, ve, mapped, false, converter, dateFormat, numberFormat, enumFormat));
        }
        return fields;
    }

    private String extractConverterClassName(VariableElement ve) {
        for (AnnotationMirror am : ve.getAnnotationMirrors()) {
            if (am.getAnnotationType().toString().equals(FieldMapping.class.getName())) {
                DeclaredType dt = am.getAnnotationType();
                TypeElement ate = (TypeElement) typeUtils.asElement(dt);
                if (ate != null) {
                    for (Element elem : ate.getEnclosedElements()) {
                        if (elem.getKind() == ElementKind.METHOD) {
                            ExecutableElement ee = (ExecutableElement) elem;
                            if (ee.getSimpleName().toString().equals("converter")) {
                                AnnotationValue av = am.getElementValues().get(ee);
                                if (av != null) {
                                    String val = av.toString();
                                    if (val != null && !val.equals("void.class")) return val;
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    private MatchResult findMatchingSourceField(FieldInfo target, List<FieldInfo> sources) {
        String mappedName = target.getMappedSourceName();
        if (mappedName.contains(".")) {
            String topLevelField = mappedName.split("\\.")[0];
            for (FieldInfo sf : sources) {
                if (sf.getFieldName().equals(topLevelField)) {
                    return new MatchResult(sf.getFieldName(), sf, true);
                }
            }
            return new MatchResult(null, null, false);
        }
        for (FieldInfo sf : sources) {
            if (sf.getFieldName().equals(mappedName)) {
                return new MatchResult(sf.getFieldName(), sf, typeUtils.isAssignable(sf.getFieldType(), target.getFieldType()));
            }
        }
        for (FieldInfo sf : sources) {
            if (sf.getFieldName().equals(target.getFieldName())) {
                return new MatchResult(sf.getFieldName(), sf, typeUtils.isAssignable(sf.getFieldType(), target.getFieldType()));
            }
        }
        return new MatchResult(null, null, false);
    }

    private FieldInfo findSourceFieldByName(List<FieldInfo> sources, String name) {
        for (FieldInfo sf : sources) if (sf.getFieldName().equals(name)) return sf;
        return null;
    }

    private TypeConverter findAutoConverter(TypeMirror sourceType, TypeMirror targetType) {
        TypeElement sourceElement = typeUtils.asElement(sourceType) instanceof TypeElement ? (TypeElement) typeUtils.asElement(sourceType) : null;
        TypeElement targetElement = typeUtils.asElement(targetType) instanceof TypeElement ? (TypeElement) typeUtils.asElement(targetType) : null;
        if (sourceElement == null || targetElement == null) return null;
        Class<?> sourceClass = loadClass(sourceElement);
        Class<?> targetClass = loadClass(targetElement);
        if (sourceClass == null || targetClass == null) return null;
        return converterRegistry.findConverter(sourceClass, targetClass);
    }

    private Class<?> loadClass(TypeElement typeElement) {
        String qualifiedName = typeElement.getQualifiedName().toString();
        try {
            return elementUtils.getTypeElement(qualifiedName).getClass();
        } catch (Exception e) {
            processingEnv.getMessager().printMessage(Diagnostic.Kind.WARNING, "Could not load class: " + qualifiedName);
            return null;
        }
    }

    private Class<?> getRawType(TypeMirror typeMirror) {
        javax.lang.model.type.TypeKind kind = typeMirror.getKind();
        if (kind.isPrimitive()) {
            switch (kind) {
                case INT: return Integer.class;
                case LONG: return Long.class;
                case DOUBLE: return Double.class;
                case FLOAT: return Float.class;
                case BOOLEAN: return Boolean.class;
                case SHORT: return Short.class;
                case BYTE: return Byte.class;
                case CHAR: return Character.class;
                default: return Object.class;
            }
        }
        TypeElement typeElement = typeUtils.asElement(typeMirror) instanceof TypeElement ? (TypeElement) typeUtils.asElement(typeMirror) : null;
        if (typeElement == null) return null;
        String qualifiedName = typeElement.getQualifiedName().toString();
        if (qualifiedName.startsWith("java.lang.")) {
            try {
                String className = qualifiedName;
                switch (className) {
                    case "java.lang.Integer": return Integer.class;
                    case "java.lang.Long": return Long.class;
                    case "java.lang.Double": return Double.class;
                    case "java.lang.String": return String.class;
                    case "java.lang.Boolean": return Boolean.class;
                    case "java.lang.Float": return Float.class;
                    case "java.lang.Short": return Short.class;
                    case "java.lang.Byte": return Byte.class;
                    case "java.lang.Character": return Character.class;
                    default: return Object.class;
                }
            } catch (Exception e) {
                return Object.class;
            }
        }
        try {
            return Class.forName(qualifiedName);
        } catch (ClassNotFoundException e) {
            return Object.class;
        }
    }

    private String getSimpleName(String qname) {
        if (qname == null) return null;
        String name = qname.endsWith(".class") ? qname.substring(0, qname.length() - 6) : qname;
        int lastDot = name.lastIndexOf('.');
        if (lastDot <= 0) return name;
        String topLevel = name.substring(lastDot + 1);
        String pkgOuter = name.substring(0, lastDot);
        int outerDot = pkgOuter.lastIndexOf('.');
        String outer = outerDot > 0 ? pkgOuter.substring(outerDot + 1) : pkgOuter;
        return Character.isUpperCase(outer.charAt(0)) ? outer + "." + topLevel : topLevel;
    }

    private String capitalize(String s) {
        return s == null || s.isEmpty() ? s : Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }

    private String buildGetterExpression(String rootParam, String mappedSourceName) {
        if (mappedSourceName.contains(".")) {
            String[] parts = mappedSourceName.split("\\.");
            StringBuilder nullCheck = new StringBuilder();
            StringBuilder getterChain = new StringBuilder(rootParam);
            
            for (int i = 0; i < parts.length; i++) {
                if (i > 0) nullCheck.append(" && ");
                nullCheck.append(getterChain).append(" != null");
                getterChain.append(".get").append(capitalize(parts[i])).append("()");
            }
            
            return "(" + nullCheck + ") ? " + getterChain + " : null";
        } else {
            return rootParam + ".get" + capitalize(mappedSourceName) + "()";
        }
    }

    private static class MatchResult {
        final String fieldName;
        final FieldInfo sourceField;
        final boolean typesAssignable;
        MatchResult(String fieldName, FieldInfo sourceField, boolean typesAssignable) {
            this.fieldName = fieldName;
            this.sourceField = sourceField;
            this.typesAssignable = typesAssignable;
        }
    }
}
