package com.mobile.framework.driver;

import com.mobile.framework.config.ConfigManager;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

import java.net.URL;
import java.time.Duration;

public class AppiumServiceManager {

    private static AppiumDriverLocalService service;

    public static void startService() {
        boolean startLocalService = Boolean.parseBoolean(
                ConfigManager.getFramework("appium.start.local.service")
        );

        if (!startLocalService) {
            return;
        }

        if (service != null && service.isRunning()) {
            return;
        }

        String host = ConfigManager.getFramework("appium.host");
        int port = Integer.parseInt(ConfigManager.getFramework("appium.port"));

        AppiumServiceBuilder builder = new AppiumServiceBuilder()
                .withIPAddress(host)
                .usingPort(port)
                .withTimeout(Duration.ofSeconds(60));

        service = AppiumDriverLocalService.buildService(builder);
        service.start();

        if (!service.isRunning()) {
            throw new RuntimeException("No fue posible iniciar Appium local service");
        }
    }

    public static void stopService() {
        if (service != null && service.isRunning()) {
            service.stop();
        }
    }

    public static URL getServiceUrl() {
        if (service != null && service.isRunning()) {
            return service.getUrl();
        }

        try {
            return new URL(
                    "http://"
                            + ConfigManager.getFramework("appium.host")
                            + ":"
                            + ConfigManager.getFramework("appium.port")
            );
        } catch (Exception e) {
            throw new RuntimeException("No se pudo construir la URL de Appium", e);
        }
    }
}