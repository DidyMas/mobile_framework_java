package com.mobile.framework.utils;

import com.mobile.framework.driver.DriverManager;
import io.appium.java_client.AppiumDriver;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.nio.file.Path;
import java.util.Base64;

public class ScreenshotUtils {

    public static String takeBase64Screenshot() {
        AppiumDriver driver = DriverManager.getDriver();
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
    }

    public static Path saveScreenshot(String fileName) {
        try {
            AppiumDriver driver = DriverManager.getDriver();
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Path target = com.mobile.framework.config.ExecutionContext
                    .getScreenshotsDir()
                    .resolve(fileName + ".png");
            FileUtils.copyFile(src, target.toFile());
            return target;
        } catch (Exception e) {
            throw new RuntimeException("No se pudo guardar screenshot", e);
        }
    }

    public static byte[] base64ToBytes(String base64) {
        return Base64.getDecoder().decode(base64);
    }
}