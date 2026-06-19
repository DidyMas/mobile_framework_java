package com.mobile.framework.pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.mobile.framework.config.ConfigManager;
import com.mobile.framework.driver.DriverManager;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.HidesKeyboard;
import io.appium.java_client.remote.SupportsContextSwitching;

public class BasePage {

    protected AppiumDriver driver;
    protected WebDriverWait wait;

    public BasePage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(ConfigManager.getIntFramework("explicit.wait", 20))
        );
    }

    protected WebElement find(By by) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    protected List<WebElement> findAll(By by) {
        try {
            return driver.findElements(by);
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }

    protected void click(By by) {
        wait.until(ExpectedConditions.elementToBeClickable(by)).click();
    }

    protected void type(By by, String text) {
        WebElement element = find(by);
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(By by) {
        return find(by).getText();
    }

    protected boolean isDisplayed(By by) {
        try {
            return find(by).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    protected boolean isAndroid() {
        String platform = ConfigManager.getFramework("platform");
        return "android-emulator".equalsIgnoreCase(platform)
                || "android".equalsIgnoreCase(platform)
                || "harmonyos-android".equalsIgnoreCase(platform);
    }

    protected boolean isIOS() {
        String platform = ConfigManager.getFramework("platform");
        return "ios-simulator".equalsIgnoreCase(platform)
                || "ios".equalsIgnoreCase(platform);
    }

    protected void switchToNative() {
        try {
            ((SupportsContextSwitching) driver).context("NATIVE_APP");
        } catch (Exception e) {
            throw new RuntimeException("No se pudo cambiar a contexto nativo", e);
        }
    }

    protected boolean switchToAnyWebview() {
        try {
            Set<String> contexts = ((SupportsContextSwitching) driver).getContextHandles();
            for (String context : contexts) {
                if (context != null && context.toUpperCase().contains("WEBVIEW")) {
                    ((SupportsContextSwitching) driver).context(context);
                    return true;
                }
            }
        } catch (Exception e) {
            System.out.println("No se pudo cambiar a WEBVIEW: " + e.getMessage());
        }
        return false;
    }

    protected WebElement pollForElement(By locator, int seconds) {
        int attempts = Math.max(seconds, 1);
        for (int i = 0; i < attempts; i++) {
            try {
                WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(1));
                return shortWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            } catch (TimeoutException e) {
                sleep(1000);
            } catch (Exception e) {
                sleep(1000);
            }
        }
        return null;
    }

    protected WebElement findByClassName(String className) {
        try {
            List<WebElement> elements = driver.findElements(By.className(className));
            if (elements != null && !elements.isEmpty()) {
                return elements.get(0);
            }
        } catch (Exception e) {
            System.out.println("No se encontró elemento por className: " + className + " - " + e.getMessage());
        }
        return null;
    }

    protected void safeClick(WebElement element) {
        Exception lastError = null;

        for (int i = 0; i < 3; i++) {
            try {
                wait.until(ExpectedConditions.visibilityOf(element));
                wait.until(ExpectedConditions.elementToBeClickable(element));
                element.click();
                return;
            } catch (Exception e) {
                lastError = e;
            }

            try {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
                return;
            } catch (Exception e) {
                lastError = e;
            }

            try {
                tapElementCenter(element);
                return;
            } catch (Exception e) {
                lastError = e;
            }

            sleep(500);
        }

        throw new RuntimeException("No se pudo hacer click en el elemento", lastError);
    }

    protected void safeType(WebElement element, String text) {
        Exception lastError = null;

        for (int i = 0; i < 3; i++) {
            try {
                wait.until(ExpectedConditions.visibilityOf(element));
                element.click();

                try {
                    element.clear();
                } catch (Exception ignored) {
                }

                element.sendKeys(text);
                return;
            } catch (StaleElementReferenceException e) {
                lastError = e;
                sleep(300);
            } catch (Exception e) {
                lastError = e;
            }

            try {
                element.click();
                driver.executeScript("mobile:type", Map.of("text", text));
                return;
            } catch (Exception e) {
                lastError = e;
            }

            sleep(500);
        }

        throw new RuntimeException("No se pudo escribir en el elemento", lastError);
    }

    protected void hideKeyboard() {
        try {
            ((HidesKeyboard) driver).hideKeyboard();
        } catch (Exception ignored) {
        }
    }

    protected boolean tryPerfectoVisualClick(String label) {
        try {
            driver.executeScript("mobile:button-text:click", Map.of("label", label));
            return true;
        } catch (Exception e) {
            System.out.println("Perfecto visual click falló para label [" + label + "]: " + e.getMessage());
            return false;
        }
    }

    protected void tapElementCenter(WebElement element) {
        int centerX = element.getRect().getX() + (element.getRect().getWidth() / 2);
        int centerY = element.getRect().getY() + (element.getRect().getHeight() / 2);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1);

        tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), centerX, centerY));
        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(List.of(tap));
    }

    protected void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    protected boolean waitForInvisibility(By locator, int seconds) {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
            return shortWait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
        } catch (Exception e) {
            return false;
        }
    }

    protected boolean waitForVisibility(By locator, int seconds) {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
            return shortWait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    protected boolean waitForText(By locator, String text, int seconds) {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
            return shortWait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
        } catch (Exception e) {
            return false;
        }
    }

    protected List<String> getAvailableContexts() {
        try {
            return new ArrayList<>(((SupportsContextSwitching) driver).getContextHandles());
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }

    protected String getCurrentContext() {
        try {
            return ((SupportsContextSwitching) driver).getContext();
        } catch (Exception e) {
            return "";
        }
    }
}