package com.jcwhmn.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface MapperAuto {
    Class<?> sourceEntity();
    Direction direction() default Direction.Both;
    String converterName() default "";
    String converterPackage() default "";
}
