package org.example.core;

import org.example.annotations.MyBean;

import java.lang.reflect.Method;

import static java.util.Arrays.stream;

public class BeanAnnotationProcessor {

    private final MyApplicationContext context;
    private final ValueAnnotationProcessor valueProcessor;

    public BeanAnnotationProcessor(MyApplicationContext context) {
        this.context = context;
        PropertiesLoader propertiesLoader = new PropertiesLoader();
        this.valueProcessor = new ValueAnnotationProcessor(propertiesLoader);
    }

    public void processConfigurationClass(Class<?> configClass) {
        Method[] methods = configClass.getDeclaredMethods();
        for (Method method : methods) {
            if (method.isAnnotationPresent(MyBean.class)) {
                processMyBeanMethod(configClass, method);
            }
        }
    }

    //  Стоит ли шкурка выделки ???
    public void processConfigurationClass2(Class<?> configClass) {
        Method[] methods = configClass.getDeclaredMethods();
        stream(methods)
                .filter(method -> method.isAnnotationPresent(MyBean.class))
                .forEach(method -> processMyBeanMethod(configClass, method));
    }


    private void processMyBeanMethod(Class<?> configClass, Method beanMethod) {
        try {
            Object configInstance = configClass.getDeclaredConstructor().newInstance();
            Object bean = beanMethod.invoke(configInstance);
            valueProcessor.injectValues(bean);
            String beanName = beanMethod.getName();
            context.registerBean(beanName, bean);
        } catch (Exception e) {
            throw new RuntimeException("Error creating bean from method: " + beanMethod.getName(), e);
        }
    }
}
