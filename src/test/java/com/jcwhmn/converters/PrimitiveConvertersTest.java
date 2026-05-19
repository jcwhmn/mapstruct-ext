package com.jcwhmn.converters;

import com.jcwhmn.annotations.TypeConverter;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class PrimitiveConvertersTest {

    @Test
    void longToString_shouldSupportCorrectTypes() {
        TypeConverter converter = new PrimitiveConverters.LongToStringConverter();
        assertThat(converter.supports(Long.class, String.class)).isTrue();
        assertThat(converter.supports(String.class, Long.class)).isFalse();
    }

    @Test
    void longToString_shouldGenerateConvertExpression() {
        TypeConverter converter = new PrimitiveConverters.LongToStringConverter();
        String expr = converter.convertExpression("value", Long.class, String.class);
        assertThat(expr).isNotNull();
        assertThat(expr).contains("value");
        assertThat(expr).contains("String.valueOf");
        assertThat(expr).contains("null");
    }

    @Test
    void longToString_shouldGenerateReverseExpression() {
        TypeConverter converter = new PrimitiveConverters.LongToStringConverter();
        String expr = converter.reverseExpression("value", String.class, Long.class);
        assertThat(expr).isNotNull();
        assertThat(expr).contains("value");
        assertThat(expr).contains("Long.parseLong");
        assertThat(expr).contains("null");
    }

    @Test
    void integerToString_shouldSupportCorrectTypes() {
        TypeConverter converter = new PrimitiveConverters.IntegerToStringConverter();
        assertThat(converter.supports(Integer.class, String.class)).isTrue();
        assertThat(converter.supports(String.class, Integer.class)).isFalse();
    }

    @Test
    void integerToString_shouldGenerateConvertExpression() {
        TypeConverter converter = new PrimitiveConverters.IntegerToStringConverter();
        String expr = converter.convertExpression("value", Integer.class, String.class);
        assertThat(expr).isNotNull();
        assertThat(expr).contains("value");
        assertThat(expr).contains("String.valueOf");
        assertThat(expr).contains("null");
    }

    @Test
    void integerToString_shouldGenerateReverseExpression() {
        TypeConverter converter = new PrimitiveConverters.IntegerToStringConverter();
        String expr = converter.reverseExpression("value", String.class, Integer.class);
        assertThat(expr).isNotNull();
        assertThat(expr).contains("value");
        assertThat(expr).contains("Integer.parseInt");
        assertThat(expr).contains("null");
    }

    @Test
    void doubleToString_shouldSupportCorrectTypes() {
        TypeConverter converter = new PrimitiveConverters.DoubleToStringConverter();
        assertThat(converter.supports(Double.class, String.class)).isTrue();
        assertThat(converter.supports(String.class, Double.class)).isFalse();
    }

    @Test
    void doubleToString_shouldGenerateConvertExpression() {
        TypeConverter converter = new PrimitiveConverters.DoubleToStringConverter();
        String expr = converter.convertExpression("value", Double.class, String.class);
        assertThat(expr).isNotNull();
        assertThat(expr).contains("value");
        assertThat(expr).contains("String.valueOf");
        assertThat(expr).contains("null");
    }

    @Test
    void doubleToString_shouldGenerateReverseExpression() {
        TypeConverter converter = new PrimitiveConverters.DoubleToStringConverter();
        String expr = converter.reverseExpression("value", String.class, Double.class);
        assertThat(expr).isNotNull();
        assertThat(expr).contains("value");
        assertThat(expr).contains("Double.parseDouble");
        assertThat(expr).contains("null");
    }

    @Test
    void bigDecimalToString_shouldSupportCorrectTypes() {
        TypeConverter converter = new PrimitiveConverters.BigDecimalToStringConverter();
        assertThat(converter.supports(BigDecimal.class, String.class)).isTrue();
        assertThat(converter.supports(String.class, BigDecimal.class)).isFalse();
    }

    @Test
    void bigDecimalToString_shouldGenerateConvertExpression() {
        TypeConverter converter = new PrimitiveConverters.BigDecimalToStringConverter();
        String expr = converter.convertExpression("value", BigDecimal.class, String.class);
        assertThat(expr).isNotNull();
        assertThat(expr).contains("value");
        assertThat(expr).contains("toString");
        assertThat(expr).contains("null");
    }

    @Test
    void bigDecimalToString_shouldGenerateReverseExpression() {
        TypeConverter converter = new PrimitiveConverters.BigDecimalToStringConverter();
        String expr = converter.reverseExpression("value", String.class, BigDecimal.class);
        assertThat(expr).isNotNull();
        assertThat(expr).contains("value");
        assertThat(expr).contains("new BigDecimal");
        assertThat(expr).contains("null");
    }

    @Test
    void stringToLong_shouldSupportCorrectTypes() {
        TypeConverter converter = new PrimitiveConverters.StringToLongConverter();
        assertThat(converter.supports(String.class, Long.class)).isTrue();
        assertThat(converter.supports(Long.class, String.class)).isFalse();
    }

    @Test
    void stringToInteger_shouldSupportCorrectTypes() {
        TypeConverter converter = new PrimitiveConverters.StringToIntegerConverter();
        assertThat(converter.supports(String.class, Integer.class)).isTrue();
        assertThat(converter.supports(Integer.class, String.class)).isFalse();
    }

    @Test
    void stringToDouble_shouldSupportCorrectTypes() {
        TypeConverter converter = new PrimitiveConverters.StringToDoubleConverter();
        assertThat(converter.supports(String.class, Double.class)).isTrue();
        assertThat(converter.supports(Double.class, String.class)).isFalse();
    }

    @Test
    void stringToBigDecimal_shouldSupportCorrectTypes() {
        TypeConverter converter = new PrimitiveConverters.StringToBigDecimalConverter();
        assertThat(converter.supports(String.class, BigDecimal.class)).isTrue();
        assertThat(converter.supports(BigDecimal.class, String.class)).isFalse();
    }
}