package com.github.estoque.annotation;


import com.github.estoque.enumeration.FilterOperator;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.RECORD_COMPONENT;

@Retention(RetentionPolicy.RUNTIME)
@Target(RECORD_COMPONENT)
public @interface FilterField {
    FilterOperator operator() default FilterOperator.EQUAL;
    String field() default "";
    String prefix() default "";
}
