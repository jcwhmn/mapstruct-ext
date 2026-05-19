package com.jcwhmn.converters;

import com.jcwhmn.annotations.TypeConverter;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class DateTimeConvertersTest {

    @Test
    void localDateTimeToString_shouldSupportCorrectTypes() {
        TypeConverter converter = new DateTimeConverters.LocalDateTimeToStringConverter();
        assertThat(converter.supports(LocalDateTime.class, String.class)).isTrue();
        assertThat(converter.supports(String.class, LocalDateTime.class)).isFalse();
        assertThat(converter.supports(LocalDateTime.class, LocalDateTime.class)).isFalse();
    }

    @Test
    void localDateTimeToString_shouldGenerateConvertExpression() {
        TypeConverter converter = new DateTimeConverters.LocalDateTimeToStringConverter();
        String expr = converter.convertExpression("dateTime", LocalDateTime.class, String.class);
        assertThat(expr).isNotNull();
        assertThat(expr).contains("dateTime");
        assertThat(expr).contains("format");
        assertThat(expr).contains("DateTimeFormatter.ISO_LOCAL_DATE_TIME");
        assertThat(expr).contains("null");
    }

    @Test
    void localDateTimeToString_shouldGenerateReverseExpression() {
        TypeConverter converter = new DateTimeConverters.LocalDateTimeToStringConverter();
        String expr = converter.reverseExpression("dateStr", String.class, LocalDateTime.class);
        assertThat(expr).isNotNull();
        assertThat(expr).contains("dateStr");
        assertThat(expr).contains("LocalDateTime.parse");
        assertThat(expr).contains("DateTimeFormatter.ISO_LOCAL_DATE_TIME");
        assertThat(expr).contains("null");
    }

    @Test
    void localDateToString_shouldSupportCorrectTypes() {
        TypeConverter converter = new DateTimeConverters.LocalDateToStringConverter();
        assertThat(converter.supports(LocalDate.class, String.class)).isTrue();
        assertThat(converter.supports(String.class, LocalDate.class)).isFalse();
    }

    @Test
    void localDateToString_shouldGenerateConvertExpression() {
        TypeConverter converter = new DateTimeConverters.LocalDateToStringConverter();
        String expr = converter.convertExpression("date", LocalDate.class, String.class);
        assertThat(expr).isNotNull();
        assertThat(expr).contains("date");
        assertThat(expr).contains("format");
        assertThat(expr).contains("DateTimeFormatter.ISO_LOCAL_DATE");
        assertThat(expr).contains("null");
    }

    @Test
    void dateToString_shouldSupportCorrectTypes() {
        TypeConverter converter = new DateTimeConverters.DateToStringConverter();
        assertThat(converter.supports(Date.class, String.class)).isTrue();
        assertThat(converter.supports(String.class, Date.class)).isFalse();
    }

    @Test
    void dateToString_shouldGenerateConvertExpression() {
        TypeConverter converter = new DateTimeConverters.DateToStringConverter();
        String expr = converter.convertExpression("date", Date.class, String.class);
        assertThat(expr).isNotNull();
        assertThat(expr).contains("date");
        assertThat(expr).contains("SimpleDateFormat");
        assertThat(expr).contains("null");
    }

    @Test
    void stringToLocalDateTime_shouldSupportCorrectTypes() {
        TypeConverter converter = new DateTimeConverters.StringToLocalDateTimeConverter();
        assertThat(converter.supports(String.class, LocalDateTime.class)).isTrue();
        assertThat(converter.supports(LocalDateTime.class, String.class)).isFalse();
    }

    @Test
    void stringToLocalDate_shouldSupportCorrectTypes() {
        TypeConverter converter = new DateTimeConverters.StringToLocalDateConverter();
        assertThat(converter.supports(String.class, LocalDate.class)).isTrue();
        assertThat(converter.supports(LocalDate.class, String.class)).isFalse();
    }

    @Test
    void stringToDate_shouldSupportCorrectTypes() {
        TypeConverter converter = new DateTimeConverters.StringToDateConverter();
        assertThat(converter.supports(String.class, Date.class)).isTrue();
        assertThat(converter.supports(Date.class, String.class)).isFalse();
    }

    @Test
    void timestampToString_shouldSupportCorrectTypes() {
        TypeConverter converter = new DateTimeConverters.TimestampToStringConverter();
        assertThat(converter.supports(java.sql.Timestamp.class, String.class)).isTrue();
        assertThat(converter.supports(String.class, java.sql.Timestamp.class)).isFalse();
    }
}