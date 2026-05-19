package com.jcwhmn.processor;

import com.jcwhmn.annotations.FieldMapping;
import com.jcwhmn.annotations.IgnoreField;
import javax.annotation.processing.ProcessingEnvironment;
import javax.lang.model.element.Element;
import javax.lang.model.element.TypeElement;
import javax.lang.model.element.VariableElement;
import javax.lang.model.type.TypeMirror;
import javax.lang.model.util.Elements;
import javax.tools.Diagnostic;
import java.util.ArrayList;
import java.util.List;

public class FieldCollector {
    private final ProcessingEnvironment processingEnv;
    private final Elements elementUtils;

    public FieldCollector(ProcessingEnvironment processingEnv) {
        this.processingEnv = processingEnv;
        this.elementUtils = processingEnv.getElementUtils();
    }

    public List<FieldInfo> collectFields(TypeElement typeElement) {
        List<FieldInfo> fields = new ArrayList<>();
        for (Element enclosed : typeElement.getEnclosedElements()) {
            if (enclosed.getKind().isField()) {
                VariableElement fieldElement = (VariableElement) enclosed;
                String fieldName = fieldElement.getSimpleName().toString();
                TypeMirror fieldType = fieldElement.asType();

                if (fieldElement.getAnnotation(IgnoreField.class) != null) {
                    fields.add(new FieldInfo(fieldName, fieldType, fieldElement, fieldName, true));
                    continue;
                }

                String mappedSourceName = fieldName;
                String converterClassName = null;
                FieldMapping mapping = fieldElement.getAnnotation(FieldMapping.class);
                if (mapping != null) {
                    String source = mapping.source();
                    if (source != null && !source.isEmpty()) {
                        mappedSourceName = source;
                    }
                    Class<?> converter = mapping.converter();
                    if (converter != null && converter != void.class) {
                        converterClassName = converter.getName();
                    }
                }
                fields.add(new FieldInfo(fieldName, fieldType, fieldElement, mappedSourceName, false, converterClassName));
            }
        }
        return fields;
    }
}
