package com.jcwhmn.converters;

import com.jcwhmn.annotations.TypeConverter;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ConverterRegistryTest implements TypeConverter {

    @Override
    public String getName() { return "TestConverter"; }

    @Override
    public boolean supports(Class<?> sourceType, Class<?> targetType) {
        return sourceType == String.class && targetType == LocalDateTime.class;
    }

    @Override
    public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
        return "testConversion";
    }

    @Override
    public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
        return "testReverseConversion";
    }

    @Test
    void shouldFindBuiltInConverterForLocalDateTimeToString() {
        ConverterRegistry registry = new ConverterRegistry();
        TypeConverter converter = registry.findConverter(LocalDateTime.class, String.class);
        assertThat(converter).isNotNull();
        assertThat(converter.getName()).isEqualTo("LocalDateTimeToString");
    }

    @Test
    void shouldFindBuiltInConverterForStringToLocalDateTime() {
        ConverterRegistry registry = new ConverterRegistry();
        TypeConverter converter = registry.findConverter(String.class, LocalDateTime.class);
        assertThat(converter).isNotNull();
        assertThat(converter.getName()).isEqualTo("StringToLocalDateTime");
    }

    @Test
    void shouldReturnNullWhenNoConverterFound() {
        ConverterRegistry registry = new ConverterRegistry();
        TypeConverter converter = registry.findConverter(Object.class, Thread.class);
        assertThat(converter).isNull();
    }

    @Test
    void shouldFindCustomRegisteredConverterBeforeBuiltIn() {
        ConverterRegistry registry = new ConverterRegistry();
        registry.register(new ConverterRegistryTest.TestConverterImpl());
        TypeConverter converter = registry.findConverter(String.class, LocalDateTime.class);
        assertThat(converter).isNotNull();
        assertThat(converter.getName()).isEqualTo("TestCustomConverter");
    }

    @Test
    void shouldReturnNullWhenNoConverterExistsForTypes() {
        ConverterRegistry registry = new ConverterRegistry();
        TypeConverter converter = registry.findConverter(Object.class, Thread.class);
        assertThat(converter).isNull();
    }

    @Test
    void shouldFindAllBuiltInConverters() {
        List<TypeConverter> builtIn = ConverterRegistry.getBuiltInConverters();
        assertThat(builtIn).isNotEmpty();
        assertThat(builtIn.size()).isEqualTo(21);
    }

    @Test
    void shouldSupportRegisteringMultipleConverters() {
        ConverterRegistry registry = new ConverterRegistry();
        registry.register(new PrimitiveConverters.LongToStringConverter());
        registry.register(new PrimitiveConverters.IntegerToStringConverter());
        TypeConverter c1 = registry.findConverter(Long.class, String.class);
        TypeConverter c2 = registry.findConverter(Integer.class, String.class);
        assertThat(c1).isNotNull();
        assertThat(c2).isNotNull();
    }

    @Test
    void shouldNotFailWhenRegisteringNull() {
        ConverterRegistry registry = new ConverterRegistry();
        registry.register(null);
        assertThat(registry.findConverter(Long.class, String.class)).isNotNull();
    }

    @Test
    void shouldFindConverterForLongToString() {
        ConverterRegistry registry = new ConverterRegistry();
        TypeConverter converter = registry.findConverter(Long.class, String.class);
        assertThat(converter).isNotNull();
        assertThat(converter.getName()).isEqualTo("LongToString");
    }

    @Test
    void shouldFindConverterForIntegerToString() {
        ConverterRegistry registry = new ConverterRegistry();
        TypeConverter converter = registry.findConverter(Integer.class, String.class);
        assertThat(converter).isNotNull();
        assertThat(converter.getName()).isEqualTo("IntegerToString");
    }

    @Test
    void shouldFindConverterForDoubleToString() {
        ConverterRegistry registry = new ConverterRegistry();
        TypeConverter converter = registry.findConverter(Double.class, String.class);
        assertThat(converter).isNotNull();
        assertThat(converter.getName()).isEqualTo("DoubleToString");
    }

    @Test
    void shouldFindConverterForStringToLong() {
        ConverterRegistry registry = new ConverterRegistry();
        TypeConverter converter = registry.findConverter(String.class, Long.class);
        assertThat(converter).isNotNull();
        assertThat(converter.getName()).isEqualTo("StringToLong");
    }

    @Test
    void shouldFindConverterForStringToInteger() {
        ConverterRegistry registry = new ConverterRegistry();
        TypeConverter converter = registry.findConverter(String.class, Integer.class);
        assertThat(converter).isNotNull();
        assertThat(converter.getName()).isEqualTo("StringToInteger");
    }

    @Test
    void shouldFindConverterForStringToDouble() {
        ConverterRegistry registry = new ConverterRegistry();
        TypeConverter converter = registry.findConverter(String.class, Double.class);
        assertThat(converter).isNotNull();
        assertThat(converter.getName()).isEqualTo("StringToDouble");
    }

    static class TestConverterImpl implements TypeConverter {
        @Override
        public String getName() { return "TestCustomConverter"; }

        @Override
        public boolean supports(Class<?> sourceType, Class<?> targetType) {
            return sourceType == String.class && targetType == LocalDateTime.class;
        }

        @Override
        public String convertExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return "customConversion";
        }

        @Override
        public String reverseExpression(String sourceExpression, Class<?> sourceType, Class<?> targetType) {
            return "customReverseConversion";
        }
    }
}