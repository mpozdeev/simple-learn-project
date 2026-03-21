package org.example.core;

import org.example.annotations.MyBean;

import java.lang.reflect.Method;
import java.util.List;

public class MyConfigurationAnnotationProcessor {

    private final MyApplicationContext context;

    private final List<Class<?>> classes;

    private final MyBeanAnnotationProcessor beanAnnotationProcessor;

    public MyConfigurationAnnotationProcessor(MyApplicationContext context) {
        this.context = context;
        this.classes = MyComponentScanner.scanForConfigurationClasses("org.example.config");
        this.beanAnnotationProcessor = new MyBeanAnnotationProcessor(context);
    }


//    public void processConfigurationClass(Class<?> configClass) {
//        Method[] methods = configClass.getDeclaredMethods();
//        for (Method method : methods) {
//            if (method.isAnnotationPresent(MyBean.class)) {
//                processMyBeanMethod(configClass, method);
//            }
//        }
//    }



}
