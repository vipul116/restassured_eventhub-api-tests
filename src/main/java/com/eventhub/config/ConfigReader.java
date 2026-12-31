package com.eventhub.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader implements Config{
    private final Properties properties = new Properties();

    public ConfigReader() {
        String env = System.getProperty("env","qa");
        String path = "config/" + env + ".properties";
        try {
            InputStream stream = getClass().getClassLoader().getResourceAsStream(path);
            if (stream == null) {
                throw new RuntimeException("Config file not found: " + path);
            }
            properties.load(stream);
        }
          catch (IOException e) {
                throw new RuntimeException("Could not read " + path, e);
            }
    }

    @Override
    public String baseUrl() {
        return properties.getProperty("base.url");
    }
}
