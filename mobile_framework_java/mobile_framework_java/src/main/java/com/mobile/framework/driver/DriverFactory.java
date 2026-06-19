package com.mobile.framework.driver;

import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.Capabilities;

import com.mobile.framework.config.ConfigManager;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;

public class DriverFactory {

    public static void initializeDriver() {
        try {
            String platform = ConfigManager.getFramework("platform");

            AppiumServiceManager.startService();
            URL serverUrl = AppiumServiceManager.getServiceUrl();

            Capabilities caps = CapabilityFactory.getCapabilities();
            AppiumDriver driver;

            if ("android-emulator".equalsIgnoreCase(platform)) {
                driver = new AndroidDriver(serverUrl, caps);
            } else if ("ios-simulator".equalsIgnoreCase(platform)) {
                driver = new IOSDriver(serverUrl, caps);
            } else {
                throw new RuntimeException("Plataforma no soportada: " + platform);
            }

            driver.manage().timeouts().implicitlyWait(
                    Duration.ofSeconds(ConfigManager.getIntFramework("implicit.wait", 10))
            );

            DriverManager.setDriver(driver);

        } catch (Exception e) {
            throw new RuntimeException("No se pudo inicializar el driver", e);
        }
    }

    public static void quitDriver() {
        AppiumDriver driver = null;

        try {
            driver = DriverManager.getDriver();
        } catch (Exception ignored) {
        }

        if (driver != null) {
            driver.quit();
        }

        DriverManager.unload();
    }
}