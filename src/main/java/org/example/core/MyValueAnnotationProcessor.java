package org.example.core;

import org.example.annotations.MyValue;

import java.lang.reflect.Field;

public class MyValueAnnotationProcessor {

    private final PropertiesLoader propertiesLoader;

    public MyValueAnnotationProcessor(PropertiesLoader propertiesLoader) {
        this.propertiesLoader = propertiesLoader;
    }

    public void injectValues(Object bean) {
        Class<?> beanClass = bean.getClass();
        Field[] fields = beanClass.getDeclaredFields();

        for (Field field : fields) {
            if (field.isAnnotationPresent(MyValue.class)) {
                injectValueIntoField(bean, field);
            }
        }
    }

    private void injectValueIntoField(Object bean, Field field) {
        try {
            MyValue myValue = field.getAnnotation(MyValue.class);
            String propertyKey = myValue.value();
            String propertyValue = propertiesLoader.getProperty(propertyKey);
            field.setAccessible(true);
            // Конвертируем property-значение в нужный тип
            Object convertedValue = convertValue(propertyValue, field.getType());

            field.set(bean, convertedValue);

            System.out.println("Инжект @MyValue в " + bean.getClass().getSimpleName()
                    + "." + field.getName() + " = " + convertedValue);

        } catch (IllegalAccessException e) {
            throw new RuntimeException("Ошибка инжекта в поле " + field.getName(), e);
        }
    }

    private Object convertValue(String value, Class<?> targetType) {
        if (targetType == String.class) {
            return value;
        } else if (targetType == Integer.TYPE || targetType == Integer.class) {
            return Integer.parseInt(value);
        } else if (targetType == Boolean.TYPE || targetType == Boolean.class) {
            return Boolean.parseBoolean(value);
        } else if (targetType == Long.TYPE || targetType == Long.class) {
            return Long.parseLong(value);
        }
        throw new UnsupportedOperationException("Type " + targetType + " not supported!");
    }


}
