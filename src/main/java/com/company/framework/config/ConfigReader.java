package com.company.framework.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public final class ConfigReader {

    private static final Properties PROPERTIES = new Properties();

    static {
        String env = System.getProperty("env", "qa");
        String path = System.getProperty("user.dir")
                + "/src/test/resources/config/" + env + ".properties";
        try (FileInputStream fis = new FileInputStream(path)) {
            PROPERTIES.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Unable to load config file: " + path, e);
        }
    }

    private ConfigReader() {}

    public static String get(String key) {
        // Allows overriding any property from CLI: -Dbrowser=firefox
        String sysProp = System.getProperty(key);
        if (sysProp != null && !sysProp.isBlank()) {
            return sysProp.trim();
        }
        String value = PROPERTIES.getProperty(key);
        if (value == null) {
            throw new RuntimeException("Property '" + key + "' not found in properties file.");
        }
        return value.trim();
    }
}