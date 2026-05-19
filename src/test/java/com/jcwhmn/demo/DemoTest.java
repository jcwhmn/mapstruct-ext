package com.jcwhmn.demo;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class DemoTest {

    @Test
    void shouldPassBasicTest() {
        assertThat(true).isTrue();
    }

    @Test
    void shouldVerifyAnnotationsExist() {
        assertThat(com.jcwhmn.annotations.MapperAuto.class).isNotNull();
        assertThat(com.jcwhmn.annotations.Direction.class).isNotNull();
        assertThat(com.jcwhmn.annotations.FieldMapping.class).isNotNull();
        assertThat(com.jcwhmn.annotations.IgnoreField.class).isNotNull();
    }

    @Test
    void shouldVerifyDirectionEnumValues() {
        com.jcwhmn.annotations.Direction[] directions = com.jcwhmn.annotations.Direction.values();
        assertThat(directions).hasSize(3);
        assertThat(com.jcwhmn.annotations.Direction.Both).isNotNull();
        assertThat(com.jcwhmn.annotations.Direction.From).isNotNull();
        assertThat(com.jcwhmn.annotations.Direction.To).isNotNull();
    }
}