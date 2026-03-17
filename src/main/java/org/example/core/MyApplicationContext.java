package org.example.core;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;

public class MyApplicationContext {

    private static final Logger log = LoggerFactory.getLogger(MyApplicationContext.class);

    private final Map<String, Object> beans = new HashMap<>();

    public void registerBean(String name, Object bean) {
        beans.put(name, bean);
        log.info("Bean is registered: '{}' = {}", name,bean);
    }

    public Object getBean(String name) {
        return beans.get(name);
    }

    public Map<String, Object> getAllBeans() {
        return new HashMap<>(beans);
    }

}
