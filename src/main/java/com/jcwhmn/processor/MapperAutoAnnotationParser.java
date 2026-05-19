package com.jcwhmn.processor;

import com.jcwhmn.annotations.Direction;
import com.jcwhmn.annotations.MapperAuto;
import javax.annotation.processing.ProcessingEnvironment;
import javax.lang.model.element.Element;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.TypeElement;
import javax.lang.model.type.TypeMirror;
import javax.lang.model.util.Elements;
import javax.lang.model.util.Types;
import javax.tools.Diagnostic;
import java.util.Map;

public class MapperAutoAnnotationParser {
    private final ProcessingEnvironment processingEnv;
    private final Elements elementUtils;
    private final Types typeUtils;

    public MapperAutoAnnotationParser(ProcessingEnvironment processingEnv) {
        this.processingEnv = processingEnv;
        this.elementUtils = processingEnv.getElementUtils();
        this.typeUtils = processingEnv.getTypeUtils();
    }

    public MapperInfo parse(Element element) {
        if (!(element instanceof TypeElement)) {
            throw new IllegalArgumentException("@MapperAuto can only be applied to classes");
        }
        TypeElement typeElement = (TypeElement) element;
        javax.lang.model.element.AnnotationMirror mirror = getAnnotationMirror(typeElement, MapperAuto.class);
        if (mirror == null) {
            throw new IllegalArgumentException("@MapperAuto annotation not found");
        }

        Map<? extends ExecutableElement, ? extends javax.lang.model.element.AnnotationValue> values = mirror.getElementValues();
        TypeMirror sourceEntityTypeMirror = null;
        Direction direction = Direction.Both;
        String converterName = "";
        String converterPackage = "";

        for (Map.Entry<? extends ExecutableElement, ? extends javax.lang.model.element.AnnotationValue> entry : values.entrySet()) {
            String methodName = entry.getKey().getSimpleName().toString();
            javax.lang.model.element.AnnotationValue value = entry.getValue();
            switch (methodName) {
                case "sourceEntity":
                    sourceEntityTypeMirror = (TypeMirror) value.getValue();
                    break;
                case "direction":
                    direction = Direction.valueOf(value.getValue().toString());
                    break;
                case "converterName":
                    converterName = value.getValue().toString();
                    break;
                case "converterPackage":
                    converterPackage = value.getValue().toString();
                    break;
            }
        }

        if (sourceEntityTypeMirror == null) {
            throw new IllegalArgumentException("@MapperAuto.sourceEntity() must be specified");
        }

        TypeElement sourceEntityElement = (TypeElement) typeUtils.asElement(sourceEntityTypeMirror);
        if (sourceEntityElement == null) {
            throw new IllegalArgumentException("Cannot resolve sourceEntity: " + sourceEntityTypeMirror);
        }

        return new MapperInfo(typeElement, sourceEntityElement, direction, converterName, converterPackage);
    }

    private javax.lang.model.element.AnnotationMirror getAnnotationMirror(TypeElement element, Class<?> annotationClass) {
        String annotationName = annotationClass.getName();
        for (javax.lang.model.element.AnnotationMirror mirror : element.getAnnotationMirrors()) {
            if (mirror.getAnnotationType().toString().equals(annotationName)) {
                return mirror;
            }
        }
        return null;
    }
}
