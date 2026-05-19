package com.jcwhmn.converters;

import com.jcwhmn.annotations.TypeConverter;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class DateTimeFormatConverter {

    public static class LocalDateTimeToStringConverter implements TypeConverter {
        private final String pattern;

        public LocalDateTimeToStringConverter() {
            this.pattern = "yyyy-MM-dd HH:mm:ss";
        }

        public LocalDateTimeToStringConverter(String pattern) {
            this.pattern = pattern != null && !pattern.isEmpty() ? pattern : "yyyy-MM-dd HH:mm:ss";
        }

        @Override
        public String getName() {
            return "LocalDateTimeToString";
        }

        @Override
        public boolean supports(Class<?> sourceType, Class<?> targetType) {
            return LocalDateTime.class.equals(sourceType) && String.class.equals(targetType);
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? " + sourceExpression + ".format(DateTimeFormatter.ofPattern(\"" + pattern + "\")) : null";
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? LocalDateTime.parse(" + sourceExpression + ", DateTimeFormatter.ofPattern(\"" + pattern + "\")) : null";
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType, String format) {
            String effectivePattern = (format != null && !format.isEmpty()) ? format : pattern;
            return sourceExpression + " != null ? " + sourceExpression + ".format(DateTimeFormatter.ofPattern(\"" + effectivePattern + "\")) : null";
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType, String format) {
            String effectivePattern = (format != null && !format.isEmpty()) ? format : pattern;
            return sourceExpression + " != null ? LocalDateTime.parse(" + sourceExpression + ", DateTimeFormatter.ofPattern(\"" + effectivePattern + "\")) : null";
        }
    }

    public static class LocalDateToStringConverter implements TypeConverter {
        private final String pattern;

        public LocalDateToStringConverter() {
            this.pattern = "yyyy-MM-dd";
        }

        public LocalDateToStringConverter(String pattern) {
            this.pattern = pattern != null && !pattern.isEmpty() ? pattern : "yyyy-MM-dd";
        }

        @Override
        public String getName() {
            return "LocalDateToString";
        }

        @Override
        public boolean supports(Class<?> sourceType, Class<?> targetType) {
            return LocalDate.class.equals(sourceType) && String.class.equals(targetType);
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? " + sourceExpression + ".format(DateTimeFormatter.ofPattern(\"" + pattern + "\")) : null";
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? LocalDate.parse(" + sourceExpression + ", DateTimeFormatter.ofPattern(\"" + pattern + "\")) : null";
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType, String format) {
            String effectivePattern = (format != null && !format.isEmpty()) ? format : pattern;
            return sourceExpression + " != null ? " + sourceExpression + ".format(DateTimeFormatter.ofPattern(\"" + effectivePattern + "\")) : null";
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType, String format) {
            String effectivePattern = (format != null && !format.isEmpty()) ? format : pattern;
            return sourceExpression + " != null ? LocalDate.parse(" + sourceExpression + ", DateTimeFormatter.ofPattern(\"" + effectivePattern + "\")) : null";
        }
    }

    public static class DateToStringConverter implements TypeConverter {
        private final String pattern;

        public DateToStringConverter() {
            this.pattern = "yyyy-MM-dd HH:mm:ss";
        }

        public DateToStringConverter(String pattern) {
            this.pattern = pattern != null && !pattern.isEmpty() ? pattern : "yyyy-MM-dd HH:mm:ss";
        }

        @Override
        public String getName() {
            return "DateToString";
        }

        @Override
        public boolean supports(Class<?> sourceType, Class<?> targetType) {
            return Date.class.equals(sourceType) && String.class.equals(targetType);
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? new java.text.SimpleDateFormat(\"" + pattern + "\").format(" + sourceExpression + ") : null";
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? new java.text.SimpleDateFormat(\"" + pattern + "\").parse(" + sourceExpression + ") : null";
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType, String format) {
            String effectivePattern = (format != null && !format.isEmpty()) ? format : pattern;
            return sourceExpression + " != null ? new java.text.SimpleDateFormat(\"" + effectivePattern + "\").format(" + sourceExpression + ") : null";
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType, String format) {
            String effectivePattern = (format != null && !format.isEmpty()) ? format : pattern;
            return sourceExpression + " != null ? new java.text.SimpleDateFormat(\"" + effectivePattern + "\").parse(" + sourceExpression + ") : null";
        }
    }

    public static class TimestampToStringConverter implements TypeConverter {
        @Override
        public String getName() {
            return "TimestampToString";
        }

        @Override
        public boolean supports(Class<?> sourceType, Class<?> targetType) {
            return java.sql.Timestamp.class.equals(sourceType) && String.class.equals(targetType);
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? " + sourceExpression + ".toInstant().toString() : null";
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? java.sql.Timestamp.valueOf(" + sourceExpression + ") : null";
        }
    }

    public static class StringToLocalDateTimeConverter implements TypeConverter {
        private final String pattern;

        public StringToLocalDateTimeConverter() {
            this.pattern = "yyyy-MM-dd HH:mm:ss";
        }

        public StringToLocalDateTimeConverter(String pattern) {
            this.pattern = pattern != null && !pattern.isEmpty() ? pattern : "yyyy-MM-dd HH:mm:ss";
        }

        @Override
        public String getName() {
            return "StringToLocalDateTime";
        }

        @Override
        public boolean supports(Class<?> sourceType, Class<?> targetType) {
            return String.class.equals(sourceType) && LocalDateTime.class.equals(targetType);
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? LocalDateTime.parse(" + sourceExpression + ", DateTimeFormatter.ofPattern(\"" + pattern + "\")) : null";
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? " + sourceExpression + ".format(DateTimeFormatter.ofPattern(\"" + pattern + "\")) : null";
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType, String format) {
            String effectivePattern = (format != null && !format.isEmpty()) ? format : pattern;
            return sourceExpression + " != null ? LocalDateTime.parse(" + sourceExpression + ", DateTimeFormatter.ofPattern(\"" + effectivePattern + "\")) : null";
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType, String format) {
            String effectivePattern = (format != null && !format.isEmpty()) ? format : pattern;
            return sourceExpression + " != null ? " + sourceExpression + ".format(DateTimeFormatter.ofPattern(\"" + effectivePattern + "\")) : null";
        }
    }

    public static class StringToLocalDateConverter implements TypeConverter {
        private final String pattern;

        public StringToLocalDateConverter() {
            this.pattern = "yyyy-MM-dd";
        }

        public StringToLocalDateConverter(String pattern) {
            this.pattern = pattern != null && !pattern.isEmpty() ? pattern : "yyyy-MM-dd";
        }

        @Override
        public String getName() {
            return "StringToLocalDate";
        }

        @Override
        public boolean supports(Class<?> sourceType, Class<?> targetType) {
            return String.class.equals(sourceType) && LocalDate.class.equals(targetType);
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? LocalDate.parse(" + sourceExpression + ", DateTimeFormatter.ofPattern(\"" + pattern + "\")) : null";
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? " + sourceExpression + ".format(DateTimeFormatter.ofPattern(\"" + pattern + "\")) : null";
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType, String format) {
            String effectivePattern = (format != null && !format.isEmpty()) ? format : pattern;
            return sourceExpression + " != null ? LocalDate.parse(" + sourceExpression + ", DateTimeFormatter.ofPattern(\"" + effectivePattern + "\")) : null";
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType, String format) {
            String effectivePattern = (format != null && !format.isEmpty()) ? format : pattern;
            return sourceExpression + " != null ? " + sourceExpression + ".format(DateTimeFormatter.ofPattern(\"" + effectivePattern + "\")) : null";
        }
    }

    public static class StringToDateConverter implements TypeConverter {
        private final String pattern;

        public StringToDateConverter() {
            this.pattern = "yyyy-MM-dd HH:mm:ss";
        }

        public StringToDateConverter(String pattern) {
            this.pattern = pattern != null && !pattern.isEmpty() ? pattern : "yyyy-MM-dd HH:mm:ss";
        }

        @Override
        public String getName() {
            return "StringToDate";
        }

        @Override
        public boolean supports(Class<?> sourceType, Class<?> targetType) {
            return String.class.equals(sourceType) && Date.class.equals(targetType);
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? new java.text.SimpleDateFormat(\"" + pattern + "\").parse(" + sourceExpression + ") : null";
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? new java.text.SimpleDateFormat(\"" + pattern + "\").format(" + sourceExpression + ") : null";
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType, String format) {
            String effectivePattern = (format != null && !format.isEmpty()) ? format : pattern;
            return sourceExpression + " != null ? new java.text.SimpleDateFormat(\"" + effectivePattern + "\").parse(" + sourceExpression + ") : null";
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType, String format) {
            String effectivePattern = (format != null && !format.isEmpty()) ? format : pattern;
            return sourceExpression + " != null ? new java.text.SimpleDateFormat(\"" + effectivePattern + "\").format(" + sourceExpression + ") : null";
        }
    }
}