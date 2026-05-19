package com.jcwhmn.converters;

import com.jcwhmn.annotations.TypeConverter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CollectionConvertersTest {

    @Test
    void listToString_shouldSupportCorrectTypes() {
        TypeConverter converter = new CollectionConverters.ListToStringConverter();
        assertThat(converter.supports(List.class, String.class)).isTrue();
        assertThat(converter.supports(String.class, List.class)).isFalse();
        assertThat(converter.supports(ArrayList.class, String.class)).isTrue();
    }

    @Test
    void listToString_shouldGenerateConvertExpression() {
        TypeConverter converter = new CollectionConverters.ListToStringConverter();
        String expr = converter.convertExpression("list", List.class, String.class);
        assertThat(expr).isNotNull();
        assertThat(expr).contains("list");
        assertThat(expr).contains("String.join");
        assertThat(expr).contains("null");
    }

    @Test
    void listToString_shouldGenerateReverseExpression() {
        TypeConverter converter = new CollectionConverters.ListToStringConverter();
        String expr = converter.reverseExpression("str", String.class, List.class);
        assertThat(expr).isNotNull();
        assertThat(expr).contains("str");
        assertThat(expr).contains("Arrays.asList");
        assertThat(expr).contains("split");
        assertThat(expr).contains("null");
    }

    @Test
    void setToString_shouldSupportCorrectTypes() {
        TypeConverter converter = new CollectionConverters.SetToStringConverter();
        assertThat(converter.supports(Set.class, String.class)).isTrue();
        assertThat(converter.supports(String.class, Set.class)).isFalse();
        assertThat(converter.supports(HashSet.class, String.class)).isTrue();
    }

    @Test
    void setToString_shouldGenerateConvertExpression() {
        TypeConverter converter = new CollectionConverters.SetToStringConverter();
        String expr = converter.convertExpression("set", Set.class, String.class);
        assertThat(expr).isNotNull();
        assertThat(expr).contains("set");
        assertThat(expr).contains("String.join");
        assertThat(expr).contains("null");
    }

    @Test
    void setToString_shouldGenerateReverseExpression() {
        TypeConverter converter = new CollectionConverters.SetToStringConverter();
        String expr = converter.reverseExpression("str", String.class, Set.class);
        assertThat(expr).isNotNull();
        assertThat(expr).contains("str");
        assertThat(expr).contains("HashSet");
        assertThat(expr).contains("split");
        assertThat(expr).contains("null");
    }

    @Test
    void arrayToString_shouldSupportCorrectTypes() {
        TypeConverter converter = new CollectionConverters.ArrayToStringConverter();
        assertThat(converter.supports(String[].class, String.class)).isTrue();
        assertThat(converter.supports(int[].class, String.class)).isTrue();
        assertThat(converter.supports(String.class, String[].class)).isFalse();
    }

    @Test
    void arrayToString_shouldGenerateConvertExpression() {
        TypeConverter converter = new CollectionConverters.ArrayToStringConverter();
        String expr = converter.convertExpression("arr", String[].class, String.class);
        assertThat(expr).isNotNull();
        assertThat(expr).contains("arr");
        assertThat(expr).contains("String.join");
        assertThat(expr).contains("Arrays.stream");
        assertThat(expr).contains("null");
    }

    @Test
    void arrayToString_shouldGenerateReverseExpression() {
        TypeConverter converter = new CollectionConverters.ArrayToStringConverter();
        String expr = converter.reverseExpression("str", String.class, String[].class);
        assertThat(expr).isNotNull();
        assertThat(expr).contains("str");
        assertThat(expr).contains("split");
        assertThat(expr).contains("null");
    }

    @Test
    void stringToList_shouldSupportCorrectTypes() {
        TypeConverter converter = new CollectionConverters.StringToListConverter();
        assertThat(converter.supports(String.class, List.class)).isTrue();
        assertThat(converter.supports(String.class, ArrayList.class)).isTrue();
        assertThat(converter.supports(List.class, String.class)).isFalse();
    }

    @Test
    void stringToList_shouldGenerateConvertExpression() {
        TypeConverter converter = new CollectionConverters.StringToListConverter();
        String expr = converter.convertExpression("str", String.class, List.class);
        assertThat(expr).isNotNull();
        assertThat(expr).contains("str");
        assertThat(expr).contains("Arrays.asList");
        assertThat(expr).contains("split");
        assertThat(expr).contains("null");
    }

    @Test
    void stringToSet_shouldSupportCorrectTypes() {
        TypeConverter converter = new CollectionConverters.StringToSetConverter();
        assertThat(converter.supports(String.class, Set.class)).isTrue();
        assertThat(converter.supports(String.class, HashSet.class)).isTrue();
        assertThat(converter.supports(Set.class, String.class)).isFalse();
    }

    @Test
    void stringToSet_shouldGenerateConvertExpression() {
        TypeConverter converter = new CollectionConverters.StringToSetConverter();
        String expr = converter.convertExpression("str", String.class, Set.class);
        assertThat(expr).isNotNull();
        assertThat(expr).contains("str");
        assertThat(expr).contains("HashSet");
        assertThat(expr).contains("split");
        assertThat(expr).contains("null");
    }

    @Test
    void stringToArray_shouldSupportCorrectTypes() {
        TypeConverter converter = new CollectionConverters.StringToArrayConverter();
        assertThat(converter.supports(String.class, String[].class)).isTrue();
        assertThat(converter.supports(String.class, int[].class)).isTrue();
        assertThat(converter.supports(String[].class, String.class)).isFalse();
    }

    @Test
    void stringToArray_shouldGenerateConvertExpression() {
        TypeConverter converter = new CollectionConverters.StringToArrayConverter();
        String expr = converter.convertExpression("str", String.class, String[].class);
        assertThat(expr).isNotNull();
        assertThat(expr).contains("str");
        assertThat(expr).contains("split");
        assertThat(expr).contains("null");
    }
}