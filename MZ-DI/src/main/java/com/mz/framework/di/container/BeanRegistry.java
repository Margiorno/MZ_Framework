package com.mz.framework.di.container;

import com.mz.framework.di.exceptions.BeanDefinitionOverrideException;
import com.mz.framework.di.exceptions.NoSuchBeanDefinitionException;
import com.mz.framework.di.model.BeanDefinition;

import java.beans.Introspector;
import java.util.HashMap;
import java.util.Map;

public class BeanRegistry {
    private final Map<String, BeanDefinition<?>> beanDefinitions = new HashMap<>();

    public BeanRegistry() {}

    public void registerBean(String beanName, BeanDefinition<?> beanDefinition) {
        if (beanDefinitions.containsKey(beanName)) {
            throw new BeanDefinitionOverrideException(beanName);
        }

        beanDefinitions.put(beanName, beanDefinition);
    }

    public BeanDefinition<?> getBeanDefinition(String beanName) {
        if (!beanDefinitions.containsKey(beanName)) {
            throw new NoSuchBeanDefinitionException(beanName);
        }

        return beanDefinitions.get(beanName);
    }
}
