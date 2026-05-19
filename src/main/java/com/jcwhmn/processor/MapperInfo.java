package com.jcwhmn.processor;

import com.jcwhmn.annotations.Direction;

import javax.lang.model.element.TypeElement;
import javax.lang.model.type.TypeMirror;
import java.util.Objects;

public final class MapperInfo {
    private final TypeElement annotatedElement;
    private final String annotatedClassName;
    private final TypeElement sourceEntityElement;
    private final String sourceEntityClassName;
    private final Direction direction;
    private final String converterName;
    private final String converterPackage;

    public MapperInfo(TypeElement annotatedElement, TypeElement sourceEntityElement,
                      Direction direction, String converterName, String converterPackage) {
        this.annotatedElement = Objects.requireNonNull(annotatedElement);
        this.annotatedClassName = annotatedElement.getQualifiedName().toString();
        this.sourceEntityElement = Objects.requireNonNull(sourceEntityElement);
        this.sourceEntityClassName = sourceEntityElement.getQualifiedName().toString();
        this.direction = Objects.requireNonNull(direction);
        this.converterName = converterName != null ? converterName : "";
        this.converterPackage = converterPackage != null ? converterPackage : "";
    }

    public TypeElement getAnnotatedElement() { return annotatedElement; }
    public String getAnnotatedClassName() { return annotatedClassName; }
    public String getAnnotatedSimpleName() {
        int lastDot = annotatedClassName.lastIndexOf('.');
        return lastDot >= 0 ? annotatedClassName.substring(lastDot + 1) : annotatedClassName;
    }
    public String getAnnotatedPackage() {
        int lastDot = annotatedClassName.lastIndexOf('.');
        return lastDot >= 0 ? annotatedClassName.substring(0, lastDot) : "";
    }
    public TypeElement getSourceEntityElement() { return sourceEntityElement; }
    public String getSourceEntityClassName() { return sourceEntityClassName; }
    public String getSourceEntitySimpleName() {
        int lastDot = sourceEntityClassName.lastIndexOf('.');
        return lastDot >= 0 ? sourceEntityClassName.substring(lastDot + 1) : sourceEntityClassName;
    }
    public Direction getDirection() { return direction; }
    public String getConverterName() { return converterName; }
    public String getEffectiveConverterName() {
        if (converterName != null && !converterName.isEmpty()) return converterName;
        return getAnnotatedSimpleName() + "Converter";
    }
    public String getConverterPackage() { return converterPackage; }
    public String getEffectiveConverterPackage() {
        if (converterPackage != null && !converterPackage.isEmpty()) return converterPackage;
        return getAnnotatedPackage();
    }
    public boolean needsFromMethod() { return direction == Direction.From || direction == Direction.Both; }
    public boolean needsToMethod() { return direction == Direction.To || direction == Direction.Both; }

    @Override
    public String toString() {
        return "MapperInfo{annotatedClassName='" + annotatedClassName + '\'' +
                ", sourceEntityClassName='" + sourceEntityClassName + '\'' +
                ", direction=" + direction + '}';
    }
}
