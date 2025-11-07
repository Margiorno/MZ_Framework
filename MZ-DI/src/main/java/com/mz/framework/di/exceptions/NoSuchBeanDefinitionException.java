package com.mz.framework.di.exceptions;

public class NoSuchBeanDefinitionException extends RuntimeException {
    public NoSuchBeanDefinitionException(String beanName) {
        super("No bean '" + beanName + "' available in the container.");
    }
}
