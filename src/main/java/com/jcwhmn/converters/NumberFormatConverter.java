package com.jcwhmn.converters;

import com.jcwhmn.annotations.TypeConverter;
import java.math.BigDecimal;

public class NumberFormatConverter {

    public static class LongToStringConverter implements TypeConverter {
        private final String pattern;

        public LongToStringConverter() {
            this.pattern = "#";
        }

        public LongToStringConverter(String pattern) {
            this.pattern = pattern != null && !pattern.isEmpty() ? pattern : "#";
        }

        @Override
        public String getName() {
            return "LongToString";
        }

        @Override
        public boolean supports(Class<?> sourceType, Class<?> targetType) {
            return Long.class.equals(sourceType) && String.class.equals(targetType);
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? String.valueOf(" + sourceExpression + ") : null";
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? Long.parseLong(" + sourceExpression + ") : null";
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType, String format) {
            if (format != null && !format.isEmpty()) {
                return sourceExpression + " != null ? new java.text.DecimalFormat(\"" + format + "\").format(" + sourceExpression + ") : null";
            }
            return convertExpression(sourceExpression, sourceType, targetType);
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType, String format) {
            if (format != null && !format.isEmpty()) {
                return sourceExpression + " != null ? new java.text.DecimalFormat(\"" + format + "\").parse(" + sourceExpression + ").longValue() : null";
            }
            return reverseExpression(sourceExpression, sourceType, targetType);
        }
    }

    public static class IntegerToStringConverter implements TypeConverter {
        private final String pattern;

        public IntegerToStringConverter() {
            this.pattern = "#";
        }

        public IntegerToStringConverter(String pattern) {
            this.pattern = pattern != null && !pattern.isEmpty() ? pattern : "#";
        }

        @Override
        public String getName() {
            return "IntegerToString";
        }

        @Override
        public boolean supports(Class<?> sourceType, Class<?> targetType) {
            return Integer.class.equals(sourceType) && String.class.equals(targetType);
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? String.valueOf(" + sourceExpression + ") : null";
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? Integer.parseInt(" + sourceExpression + ") : null";
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType, String format) {
            if (format != null && !format.isEmpty()) {
                return sourceExpression + " != null ? new java.text.DecimalFormat(\"" + format + "\").format(" + sourceExpression + ") : null";
            }
            return convertExpression(sourceExpression, sourceType, targetType);
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType, String format) {
            if (format != null && !format.isEmpty()) {
                return sourceExpression + " != null ? new java.text.DecimalFormat(\"" + format + "\").parse(" + sourceExpression + ").intValue() : null";
            }
            return reverseExpression(sourceExpression, sourceType, targetType);
        }
    }

    public static class DoubleToStringConverter implements TypeConverter {
        private final String pattern;

        public DoubleToStringConverter() {
            this.pattern = "#.00";
        }

        public DoubleToStringConverter(String pattern) {
            this.pattern = pattern != null && !pattern.isEmpty() ? pattern : "#.00";
        }

        @Override
        public String getName() {
            return "DoubleToString";
        }

        @Override
        public boolean supports(Class<?> sourceType, Class<?> targetType) {
            return Double.class.equals(sourceType) && String.class.equals(targetType);
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? String.valueOf(" + sourceExpression + ") : null";
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? Double.parseDouble(" + sourceExpression + ") : null";
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType, String format) {
            if (format != null && !format.isEmpty()) {
                return sourceExpression + " != null ? new java.text.DecimalFormat(\"" + format + "\").format(" + sourceExpression + ") : null";
            }
            return convertExpression(sourceExpression, sourceType, targetType);
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType, String format) {
            if (format != null && !format.isEmpty()) {
                return sourceExpression + " != null ? new java.text.DecimalFormat(\"" + format + "\").parse(" + sourceExpression + ").doubleValue() : null";
            }
            return reverseExpression(sourceExpression, sourceType, targetType);
        }
    }

    public static class BigDecimalToStringConverter implements TypeConverter {
        private final String pattern;

        public BigDecimalToStringConverter() {
            this.pattern = "#.00";
        }

        public BigDecimalToStringConverter(String pattern) {
            this.pattern = pattern != null && !pattern.isEmpty() ? pattern : "#.00";
        }

        @Override
        public String getName() {
            return "BigDecimalToString";
        }

        @Override
        public boolean supports(Class<?> sourceType, Class<?> targetType) {
            return BigDecimal.class.equals(sourceType) && String.class.equals(targetType);
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? " + sourceExpression + ".toString() : null";
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? new BigDecimal(" + sourceExpression + ") : null";
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType, String format) {
            if (format != null && !format.isEmpty()) {
                return sourceExpression + " != null ? new java.text.DecimalFormat(\"" + format + "\").format(" + sourceExpression + ") : null";
            }
            return convertExpression(sourceExpression, sourceType, targetType);
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType, String format) {
            if (format != null && !format.isEmpty()) {
                return sourceExpression + " != null ? new java.text.DecimalFormat(\"" + format + "\").parse(" + sourceExpression + ") : null";
            }
            return reverseExpression(sourceExpression, sourceType, targetType);
        }
    }

    public static class StringToLongConverter implements TypeConverter {
        @Override
        public String getName() {
            return "StringToLong";
        }

        @Override
        public boolean supports(Class<?> sourceType, Class<?> targetType) {
            return String.class.equals(sourceType) && Long.class.equals(targetType);
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? Long.parseLong(" + sourceExpression + ") : null";
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? String.valueOf(" + sourceExpression + ") : null";
        }
    }

    public static class StringToIntegerConverter implements TypeConverter {
        @Override
        public String getName() {
            return "StringToInteger";
        }

        @Override
        public boolean supports(Class<?> sourceType, Class<?> targetType) {
            return String.class.equals(sourceType) && Integer.class.equals(targetType);
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? Integer.parseInt(" + sourceExpression + ") : null";
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? String.valueOf(" + sourceExpression + ") : null";
        }
    }

    public static class StringToDoubleConverter implements TypeConverter {
        @Override
        public String getName() {
            return "StringToDouble";
        }

        @Override
        public boolean supports(Class<?> sourceType, Class<?> targetType) {
            return String.class.equals(sourceType) && Double.class.equals(targetType);
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? Double.parseDouble(" + sourceExpression + ") : null";
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? String.valueOf(" + sourceExpression + ") : null";
        }
    }

    public static class StringToBigDecimalConverter implements TypeConverter {
        @Override
        public String getName() {
            return "StringToBigDecimal";
        }

        @Override
        public boolean supports(Class<?> sourceType, Class<?> targetType) {
            return String.class.equals(sourceType) && BigDecimal.class.equals(targetType);
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? new BigDecimal(" + sourceExpression + ") : null";
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? " + sourceExpression + ".toString() : null";
        }
    }
}