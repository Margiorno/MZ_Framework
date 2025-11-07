package com.mz.framework.di.model;

public class BeanDefinition<T> {
    private String beanName;
    private Class<T> beanClass;
    private T beanInstance;

    public BeanDefinition(String beanName, Class<T> beanClass, T beanInstance) {
        this.beanName = beanName;
        this.beanClass = beanClass;
        this.beanInstance = beanInstance;
    }

    public String getBeanName() {
        return beanName;
    }

    public void setBeanName(String beanName) {
        this.beanName = beanName;
    }

    public Class<T> getBeanClass() {
        return beanClass;
    }

    public void setBeanClass(Class<T> beanClass) {
        this.beanClass = beanClass;
    }

    public T getBeanInstance() {
        return beanInstance;
    }

    public void setBeanInstance(T beanInstance) {
        this.beanInstance = beanInstance;
    }
}
