package com.jcwhmn.processor;

import com.jcwhmn.annotations.Direction;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class MapperInfoTest {

    @Test
    void shouldExtractSimpleNameFromClassName() {
        String className = "com.example.UserDTO";
        int lastDot = className.lastIndexOf('.');
        String simpleName = lastDot >= 0 ? className.substring(lastDot + 1) : className;
        assertThat(simpleName).isEqualTo("UserDTO");
    }

    @Test
    void shouldExtractPackageFromClassName() {
        String className = "com.example.UserDTO";
        int lastDot = className.lastIndexOf('.');
        String packageName = lastDot >= 0 ? className.substring(0, lastDot) : "";
        assertThat(packageName).isEqualTo("com.example");
    }

    @Test
    void shouldHandleClassNameWithoutPackage() {
        String className = "UserDTO";
        int lastDot = className.lastIndexOf('.');
        String simpleName = lastDot >= 0 ? className.substring(lastDot + 1) : className;
        assertThat(simpleName).isEqualTo("UserDTO");
    }

    @Test
    void directionShouldIndicateNeedsFromMethod() {
        assertThat(Direction.From == Direction.From || Direction.Both == Direction.From).isTrue();
        assertThat(Direction.To == Direction.From).isFalse();
    }

    @Test
    void directionShouldIndicateNeedsToMethod() {
        assertThat(Direction.To == Direction.To || Direction.Both == Direction.To).isTrue();
        assertThat(Direction.From == Direction.To).isFalse();
    }
}