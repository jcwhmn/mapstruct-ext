package com.jcwhmn.converters;

import com.jcwhmn.annotations.TypeConverter;
import java.util.ArrayList;
import java.util.List;

public class ConverterRegistry {

    private static final List<TypeConverter> BUILT_IN_CONVERTERS = new ArrayList<>();

    static {
        BUILT_IN_CONVERTERS.add(new DateTimeFormatConverter.LocalDateTimeToStringConverter());
        BUILT_IN_CONVERTERS.add(new DateTimeFormatConverter.LocalDateToStringConverter());
        BUILT_IN_CONVERTERS.add(new DateTimeFormatConverter.DateToStringConverter());
        BUILT_IN_CONVERTERS.add(new DateTimeFormatConverter.TimestampToStringConverter());
        BUILT_IN_CONVERTERS.add(new DateTimeFormatConverter.StringToLocalDateTimeConverter());
        BUILT_IN_CONVERTERS.add(new DateTimeFormatConverter.StringToLocalDateConverter());
        BUILT_IN_CONVERTERS.add(new DateTimeFormatConverter.StringToDateConverter());
        BUILT_IN_CONVERTERS.add(new NumberFormatConverter.LongToStringConverter());
        BUILT_IN_CONVERTERS.add(new NumberFormatConverter.IntegerToStringConverter());
        BUILT_IN_CONVERTERS.add(new NumberFormatConverter.DoubleToStringConverter());
        BUILT_IN_CONVERTERS.add(new NumberFormatConverter.BigDecimalToStringConverter());
        BUILT_IN_CONVERTERS.add(new NumberFormatConverter.StringToLongConverter());
        BUILT_IN_CONVERTERS.add(new NumberFormatConverter.StringToIntegerConverter());
        BUILT_IN_CONVERTERS.add(new NumberFormatConverter.StringToDoubleConverter());
        BUILT_IN_CONVERTERS.add(new NumberFormatConverter.StringToBigDecimalConverter());
        BUILT_IN_CONVERTERS.add(new CollectionConverters.ListToStringConverter());
        BUILT_IN_CONVERTERS.add(new CollectionConverters.SetToStringConverter());
        BUILT_IN_CONVERTERS.add(new CollectionConverters.ArrayToStringConverter());
        BUILT_IN_CONVERTERS.add(new CollectionConverters.StringToListConverter());
        BUILT_IN_CONVERTERS.add(new CollectionConverters.StringToSetConverter());
        BUILT_IN_CONVERTERS.add(new CollectionConverters.StringToArrayConverter());
        BUILT_IN_CONVERTERS.add(new EnumFormatConverter.EnumToOrdinalConverter());
        BUILT_IN_CONVERTERS.add(new EnumFormatConverter.EnumToNameConverter());
    }

    private final List<TypeConverter> customConverters = new ArrayList<>();

    public ConverterRegistry() {
    }

    public ConverterRegistry(List<TypeConverter> customConverters) {
        if (customConverters != null) {
            this.customConverters.addAll(customConverters);
        }
    }

    public void register(TypeConverter converter) {
        if (converter != null) {
            customConverters.add(converter);
        }
    }

    public TypeConverter findConverter(Class<?> sourceType, Class<?> targetType) {
        for (TypeConverter converter : customConverters) {
            if (converter.supports(sourceType, targetType)) {
                return converter;
            }
        }
        for (TypeConverter converter : BUILT_IN_CONVERTERS) {
            if (converter.supports(sourceType, targetType)) {
                return converter;
            }
        }
        return null;
    }

    public static List<TypeConverter> getBuiltInConverters() {
        return new ArrayList<>(BUILT_IN_CONVERTERS);
    }
}