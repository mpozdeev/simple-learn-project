package org.example.core;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class PropertiesLoader {

    private static final Logger log = LoggerFactory.getLogger(PropertiesLoader.class);

    private final Map<String, String> properties = new HashMap<>();

    public PropertiesLoader() {
        loadProperties();
    }

    private void loadProperties() {
        Properties props = new Properties();
        try (InputStream input = getClass().getClassLoader()
                .getResourceAsStream("application.properties")) {

            if (input == null) {
                log.error("File application.properties not found !!!");
                return;
            }

            props.load(input);
            props.forEach((key, value) -> properties.put((String) key, (String) value));
            log.info("Loaded properties: {}", properties.size());

        } catch (IOException e) {
            throw new RuntimeException("Error loading application.properties file", e);
        }
    }

    public String getProperty(String key) {
        String value = properties.get(key);
        if (value == null) {
            throw new RuntimeException("Property '" + key + "' not found in properties-file!");
        }
        return value;
    }


}
