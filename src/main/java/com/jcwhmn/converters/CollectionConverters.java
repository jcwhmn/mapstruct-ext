package com.jcwhmn.converters;

import com.jcwhmn.annotations.TypeConverter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class CollectionConverters {

    public static class ListToStringConverter implements TypeConverter {
        @Override
        public String getName() {
            return "ListToString";
        }

        @Override
        public boolean supports(Class<?> sourceType, Class<?> targetType) {
            return List.class.isAssignableFrom(sourceType) && String.class.equals(targetType);
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? String.join(\",\", " + sourceExpression + ") : null";
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null && !" + sourceExpression + ".isEmpty() ? Arrays.asList(" + sourceExpression + ".split(\",\")) : Collections.emptyList()";
        }
    }

    public static class SetToStringConverter implements TypeConverter {
        @Override
        public String getName() {
            return "SetToString";
        }

        @Override
        public boolean supports(Class<?> sourceType, Class<?> targetType) {
            return Set.class.isAssignableFrom(sourceType) && String.class.equals(targetType);
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? String.join(\",\", " + sourceExpression + ") : null";
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null && !" + sourceExpression + ".isEmpty() ? new java.util.HashSet<>(Arrays.asList(" + sourceExpression + ".split(\",\"))) : Collections.emptySet()";
        }
    }

    public static class ArrayToStringConverter implements TypeConverter {
        @Override
        public String getName() {
            return "ArrayToString";
        }

        @Override
        public boolean supports(Class<?> sourceType, Class<?> targetType) {
            return sourceType.isArray() && String.class.equals(targetType);
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? String.join(\",\", java.util.Arrays.stream(" + sourceExpression + ").boxed().map(Object::toString).collect(Collectors.toList())) : null";
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null && !" + sourceExpression + ".isEmpty() ? " + sourceExpression + ".split(\",\") : new String[0]";
        }
    }

    public static class StringToListConverter implements TypeConverter {
        @Override
        public String getName() {
            return "StringToList";
        }

        @Override
        public boolean supports(Class<?> sourceType, Class<?> targetType) {
            return String.class.equals(sourceType) && List.class.isAssignableFrom(targetType);
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null && !" + sourceExpression + ".isEmpty() ? Arrays.asList(" + sourceExpression + ".split(\",\")) : Collections.emptyList()";
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? String.join(\",\", " + sourceExpression + ") : null";
        }
    }

    public static class StringToSetConverter implements TypeConverter {
        @Override
        public String getName() {
            return "StringToSet";
        }

        @Override
        public boolean supports(Class<?> sourceType, Class<?> targetType) {
            return String.class.equals(sourceType) && Set.class.isAssignableFrom(targetType);
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null && !" + sourceExpression + ".isEmpty() ? new java.util.HashSet<>(Arrays.asList(" + sourceExpression + ".split(\",\"))) : Collections.emptySet()";
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? String.join(\",\", " + sourceExpression + ") : null";
        }
    }

    public static class StringToArrayConverter implements TypeConverter {
        @Override
        public String getName() {
            return "StringToArray";
        }

        @Override
        public boolean supports(Class<?> sourceType, Class<?> targetType) {
            return String.class.equals(sourceType) && targetType.isArray();
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null && !" + sourceExpression + ".isEmpty() ? " + sourceExpression + ".split(\",\") : new String[0]";
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return sourceExpression + " != null ? String.join(\",\", java.util.Arrays.stream(" + sourceExpression + ").boxed().map(Object::toString).collect(Collectors.toList())) : null";
        }
    }
}