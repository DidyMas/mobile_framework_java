package com.mobile.framework.driver;

import io.appium.java_client.AppiumDriver;

public class DriverManager {

    private static final ThreadLocal<AppiumDriver> DRIVER = new ThreadLocal<>();

    public static void setDriver(AppiumDriver driver) {
        DRIVER.set(driver);
    }

    public static AppiumDriver getDriver() {
        AppiumDriver driver = DRIVER.get();

        if (driver == null) {
            throw new IllegalStateException("Driver no inicializado para este hilo");
        }

        return driver;
    }

    public static void unload() {
        DRIVER.remove();
    }
}