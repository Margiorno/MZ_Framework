package com.mz.framework.di.model;

public class BeanDefinition<T> {
    private Class<T> beanClass;
    private T beanInstance;
    private Scope scope;

    public BeanDefinition(Class<T> beanClass, T beanInstance, Scope scope) {
        this.beanClass = beanClass;
        this.beanInstance = beanInstance;
        this.scope = scope;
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

    public Scope getScope() {
        return scope;
    }

    public void setScope(Scope scope) {
        this.scope = scope;
    }
}
