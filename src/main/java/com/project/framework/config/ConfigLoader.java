package com.project.framework.config;

import java.io.InputStream;
import java.util.Properties;

public class ConfigLoader {

    private static final Properties config = new Properties();
    private static final Properties testData = new Properties();
    private static String env;

    static {
        env = System.getProperty("env", "stage");
        load("config", config, env);
        load("testdata", testData, env);
    }

    private static void load(String file, Properties props, String environment) {
        try (InputStream is = ConfigLoader.class.getClassLoader().getResourceAsStream(file + "-" + environment + ".properties")) {
            if (is == null) {
                throw new RuntimeException(file + " not found");
            }
            props.load(is);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load " + file, e);
        }
    }

    public static String get(String key) {
        return config.getProperty(key);
    }

    public static String getTestData(String key) {
        return testData.getProperty(key);
    }
}