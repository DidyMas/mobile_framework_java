package com.mobile.framework.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigManager {

    private static final Properties FRAMEWORK = new Properties();
    private static final Properties PLATFORM = new Properties();
    private static final Properties EMAIL = new Properties();

    static {
        load(FRAMEWORK, "config/framework.properties");

        String selectedPlatform = System.getProperty("platform",
                FRAMEWORK.getProperty("platform", "android-emulator"));

        if ("android-emulator".equalsIgnoreCase(selectedPlatform)) {
            load(PLATFORM, "config/android-emulator.properties");
        } else if ("ios-simulator".equalsIgnoreCase(selectedPlatform)) {
            load(PLATFORM, "config/ios-simulator.properties");
        } else {
            throw new RuntimeException("Plataforma no soportada: " + selectedPlatform);
        }

        load(EMAIL, "config/email.properties");
    }

    private static void load(Properties props, String path) {
        try (FileInputStream fis = new FileInputStream(path)) {
            props.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("No se pudo cargar: " + path, e);
        }
    }

    public static String getFramework(String key) {
        return System.getProperty(key, FRAMEWORK.getProperty(key));
    }

    public static String getPlatform(String key) {
        return System.getProperty(key, PLATFORM.getProperty(key));
    }

    public static String getEmail(String key) {
        return System.getProperty(key, EMAIL.getProperty(key));
    }

    public static int getIntFramework(String key, int defaultValue) {
        String value = getFramework(key);
        return value == null ? defaultValue : Integer.parseInt(value);
    }
}