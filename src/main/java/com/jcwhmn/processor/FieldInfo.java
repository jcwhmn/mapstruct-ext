package com.jcwhmn.processor;

import com.jcwhmn.annotations.EnumFormat;
import javax.lang.model.element.Element;
import javax.lang.model.type.TypeMirror;
import java.util.Objects;

public final class FieldInfo {
    private final String fieldName;
    private final TypeMirror fieldType;
    private final Element sourceElement;
    private final String mappedSourceName;
    private final boolean ignored;
    private final String converterClassName;
    private final String dateFormat;
    private final String numberFormat;
    private final EnumFormat enumFormat;

    public FieldInfo(String fieldName, TypeMirror fieldType, Element sourceElement,
                     String mappedSourceName, boolean ignored) {
        this(fieldName, fieldType, sourceElement, mappedSourceName, ignored, null, "", "", EnumFormat.NAME);
    }

    public FieldInfo(String fieldName, TypeMirror fieldType, Element sourceElement,
                     String mappedSourceName, boolean ignored, String converterClassName) {
        this(fieldName, fieldType, sourceElement, mappedSourceName, ignored, converterClassName, "", "", EnumFormat.NAME);
    }

    public FieldInfo(String fieldName, TypeMirror fieldType, Element sourceElement,
                     String mappedSourceName, boolean ignored, String converterClassName,
                     String dateFormat, String numberFormat, EnumFormat enumFormat) {
        this.fieldName = Objects.requireNonNull(fieldName);
        this.fieldType = Objects.requireNonNull(fieldType);
        this.sourceElement = sourceElement;
        this.mappedSourceName = mappedSourceName != null ? mappedSourceName : fieldName;
        this.ignored = ignored;
        this.converterClassName = converterClassName;
        this.dateFormat = dateFormat != null ? dateFormat : "";
        this.numberFormat = numberFormat != null ? numberFormat : "";
        this.enumFormat = enumFormat != null ? enumFormat : EnumFormat.NAME;
    }

    public String getFieldName() { return fieldName; }
    public TypeMirror getFieldType() { return fieldType; }
    public Element getSourceElement() { return sourceElement; }
    public String getMappedSourceName() { return mappedSourceName; }
    public boolean isIgnored() { return ignored; }
    public String getConverterClassName() { return converterClassName; }
    public boolean hasConverter() { return converterClassName != null && !converterClassName.isEmpty(); }
    public String getDateFormat() { return dateFormat; }
    public String getNumberFormat() { return numberFormat; }
    public EnumFormat getEnumFormat() { return enumFormat; }
    public boolean hasDateFormat() { return dateFormat != null && !dateFormat.isEmpty(); }
    public boolean hasNumberFormat() { return numberFormat != null && !numberFormat.isEmpty(); }
    public boolean hasEnumFormat() { return enumFormat != null && enumFormat != EnumFormat.NAME; }
}