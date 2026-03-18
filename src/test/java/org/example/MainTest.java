package org.example;

import org.example.config.AppConfig;
import org.example.core.MyBeanAnnotationProcessor;
import org.example.core.MyApplicationContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class MainTest {

    private MyApplicationContext context;

    @BeforeEach
    void setUp() {
        context = new MyApplicationContext();
        MyBeanAnnotationProcessor processor = new MyBeanAnnotationProcessor(context);
        processor.processConfigurationClass(AppConfig.class);
    }

    @Test
    void testPositive1() {
        assertNotNull(context.getBean("account"));
    }

    @Test
    void testPositive2() {
        assertNotNull(context.getBean("person"));
    }

    @Test
    void testNegative1() {
        assertNull(context.getBean("order"));
    }

    @Test
    void testNegative2() {
        assertNull(context.getBean("user"));
    }
}