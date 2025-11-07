package com.mz.framework.di.exceptions;

public class BeanDefinitionOverrideException extends RuntimeException {
    public BeanDefinitionOverrideException(String beanName) {
        super("Bean '" + beanName + "' already exists in the container.");
    }
}
