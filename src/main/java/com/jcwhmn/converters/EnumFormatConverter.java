package com.jcwhmn.converters;

import com.jcwhmn.annotations.EnumFormat;
import com.jcwhmn.annotations.TypeConverter;

public class EnumFormatConverter {

    public static class EnumToOrdinalConverter implements TypeConverter {
        @Override
        public String getName() {
            return "EnumToOrdinal";
        }

        @Override
        public boolean supports(Class<?> sourceType, Class<?> targetType) {
            return sourceType.isEnum() && (Integer.class.equals(targetType) || int.class.equals(targetType));
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? ((Enum<?>)(Object)" + sourceExpression + ").ordinal() : null";
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? " + sourceType.getName() + ".values()[" + sourceExpression + "] : null";
        }
    }

    public static class EnumToNameConverter implements TypeConverter {
        @Override
        public String getName() {
            return "EnumToName";
        }

        @Override
        public boolean supports(Class<?> sourceType, Class<?> targetType) {
            return sourceType.isEnum() && String.class.equals(targetType);
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? ((Enum<?>)(Object)" + sourceExpression + ").name() : null";
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? Enum.valueOf((Class<Enum>)" + sourceType.getName() + ".class, " + sourceExpression + ") : null";
        }
    }

    public static class StringToEnumConverter implements TypeConverter {
        private final String enumClassName;

        public StringToEnumConverter(String enumClassName) {
            this.enumClassName = enumClassName;
        }

        @Override
        public String getName() {
            return "StringToEnum";
        }

        @Override
        public boolean supports(Class<?> sourceType, Class<?> targetType) {
            return String.class.equals(sourceType) && targetType.isEnum();
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? Enum.valueOf((Class<Enum>)" + targetType.getName() + ".class, " + sourceExpression + ") : null";
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? ((Enum<?>)(Object)" + sourceExpression + ").name() : null";
        }
    }

    public static class IntegerToEnumConverter implements TypeConverter {
        private final String enumClassName;

        public IntegerToEnumConverter(String enumClassName) {
            this.enumClassName = enumClassName;
        }

        @Override
        public String getName() {
            return "IntegerToEnum";
        }

        @Override
        public boolean supports(Class<?> sourceType, Class<?> targetType) {
            return (Integer.class.equals(sourceType) || int.class.equals(sourceType)) && targetType.isEnum();
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? " + targetType.getName() + ".values()[" + sourceExpression + "] : null";
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? ((Enum<?>)(Object)" + sourceExpression + ").ordinal() : null";
        }
    }
}