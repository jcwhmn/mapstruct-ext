package com.jcwhmn.annotations;

public interface TypeConverter {
    String getName();
    boolean supports(Class<?> sourceType, Class<?> targetType);
    String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType);
    String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType);
    default String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType, String format) {
        return convertExpression(sourceExpression, sourceType, targetType);
    }
    default String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType, String format) {
        return reverseExpression(sourceExpression, sourceType, targetType);
    }
}