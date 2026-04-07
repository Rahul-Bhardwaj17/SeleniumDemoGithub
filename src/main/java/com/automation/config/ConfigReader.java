package com.automation.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Helper class to read configuration properties from config/config.properties
 */
public class ConfigReader {
    // private static Properties props = new Properties();
    private static Properties props = new Properties();

    static {
        try (FileInputStream fis = new FileInputStream("config/config.properties")) {
            props.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load configuration", e);
        }
    }

    // public static String get(String key) {
    // return props.getProperty(key);
    // }

    public static String get(String key) {
        return System.getProperty(key, props.getProperty(key));
    }
}
