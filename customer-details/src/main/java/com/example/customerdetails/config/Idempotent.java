package com.example.customerdetails.config;

import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface Idempotent {

    String key();
    long expirre() default 5L;
    String message() default "重复提交，请勿频繁操作";
}
