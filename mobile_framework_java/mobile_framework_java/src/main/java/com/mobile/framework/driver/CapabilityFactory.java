package com.mobile.framework.driver;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.Capabilities;

import com.mobile.framework.config.ConfigManager;

import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.options.XCUITestOptions;

public class CapabilityFactory {

    public static Capabilities getCapabilities() {
        String platform = ConfigManager.getFramework("platform");

        if ("android-emulator".equalsIgnoreCase(platform)) {
            UiAutomator2Options options = new UiAutomator2Options();

            String deviceName = ConfigManager.getPlatform("deviceName");
            String udid = ConfigManager.getPlatform("udid");
            String platformVersion = ConfigManager.getPlatform("platformVersion");
            String appPath = ConfigManager.getPlatform("appPath");
            String appPackage = ConfigManager.getPlatform("appPackage");
            String appActivity = ConfigManager.getPlatform("appActivity");

            System.out.println("platform=" + platform);
            System.out.println("deviceName=" + deviceName);
            System.out.println("udid=" + udid);
            System.out.println("platformVersion=" + platformVersion);
            System.out.println("appPath=" + appPath);
            System.out.println("appPackage=" + appPackage);
            System.out.println("appActivity=" + appActivity);

            options.setPlatformName("Android");
            options.setAutomationName("UiAutomator2");

            if (deviceName != null && !deviceName.isBlank()) {
                options.setDeviceName(deviceName);
            }
            if (udid != null && !udid.isBlank()) {
                options.setUdid(udid);
            }
            if (platformVersion != null && !platformVersion.isBlank()) {
                options.setPlatformVersion(platformVersion);
            }
            if (appPath != null && !appPath.isBlank()) {
                options.setApp(new File(appPath).getAbsolutePath());
            }
            if (appPackage != null && !appPackage.isBlank()) {
                options.setAppPackage(appPackage);
            }
            if (appActivity != null && !appActivity.isBlank()) {
                options.setAppActivity(appActivity);
            }

            options.setAutoGrantPermissions(true);
            options.setNoReset(false);
            options.setNewCommandTimeout(Duration.ofSeconds(120));

            return options;
        }

        if ("ios-simulator".equalsIgnoreCase(platform)) {
            XCUITestOptions options = new XCUITestOptions();

            String deviceName = ConfigManager.getPlatform("deviceName");
            String udid = ConfigManager.getPlatform("udid");
            String platformVersion = ConfigManager.getPlatform("platformVersion");
            String appPath = ConfigManager.getPlatform("appPath");
            String bundleId = ConfigManager.getPlatform("bundleId");

            options.setPlatformName("iOS");
            options.setAutomationName("XCUITest");

            if (deviceName != null && !deviceName.isBlank()) {
                options.setDeviceName(deviceName);
            }
            if (udid != null && !udid.isBlank()) {
                options.setUdid(udid);
            }
            if (platformVersion != null && !platformVersion.isBlank()) {
                options.setPlatformVersion(platformVersion);
            }
            if (appPath != null && !appPath.isBlank()) {
                options.setApp(new File(appPath).getAbsolutePath());
            }
            if (bundleId != null && !bundleId.isBlank()) {
                options.setBundleId(bundleId);
            }

            options.setAutoAcceptAlerts(true);
            options.setNoReset(false);
            options.setNewCommandTimeout(Duration.ofSeconds(120));

            return options;
        }

        throw new RuntimeException("Plataforma no soportada: " + platform);
    }
}