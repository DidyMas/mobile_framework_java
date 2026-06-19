package com.mobile.framework.pages;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.mobile.framework.objects.android.LoginObjectsAndroid;
import com.mobile.framework.objects.ios.LoginObjectsIOS;

import io.appium.java_client.AppiumBy;

public class LoginPage extends BasePage {

    public boolean fillLoginCredentials(String username, String password) {
        switchToNative();

        if (isAndroid()) {
            if (tryFillAndroidNative(username, password)) {
                return true;
            }
        } else {
            if (tryFillIOSNative(username, password)) {
                return true;
            }
        }

        if (switchToAnyWebview()) {
            if (tryFillWebView(username, password)) {
                switchToNative();
                return true;
            }
        }

        return tryPerfectoVisualLogin(username, password);
    }

    public boolean clickLoginButton() {
        switchToNative();

        if (isAndroid()) {
            if (tryClickAndroidLoginNative()) {
                return true;
            }
        } else {
            if (tryClickIOSLoginNative()) {
                return true;
            }
        }

        if (switchToAnyWebview()) {
            if (tryClickLoginWebView()) {
                switchToNative();
                return true;
            }
        }

        return tryPerfectoVisualClick("Log into my account");
    }

    public boolean login(String username, String password) {
        boolean filled = fillLoginCredentials(username, password);
        if (!filled) {
            return false;
        }
        return clickLoginButton();
    }

    private boolean tryFillAndroidNative(String username, String password) {
        try {
            WebElement usernameField = pollForElement(LoginObjectsAndroid.USERNAME_BY_XPATH, 10);
            WebElement passwordField = pollForElement(LoginObjectsAndroid.PASSWORD_BY_XPATH, 10);

            if (usernameField == null || passwordField == null) {
                List<WebElement> editTexts = driver.findElements(LoginObjectsAndroid.GENERIC_EDIT_TEXTS);
                if (editTexts.size() >= 2) {
                    usernameField = editTexts.get(0);
                    passwordField = editTexts.get(1);
                }
            }

            if (usernameField != null && passwordField != null) {
                typeInto(usernameField, username);
                typeInto(passwordField, password);
                return true;
            }
        } catch (Exception e) {
            System.out.println("Android native fill failed: " + e.getMessage());
        }
        return false;
    }

    private boolean tryClickAndroidLoginNative() {
        try {
            switchToNative();

            WebElement loginButton = null;

            try {
                loginButton = driver.findElement(
                        AppiumBy.androidUIAutomator(
                                "new UiScrollable(new UiSelector().scrollable(true))" +
                                ".scrollIntoView(new UiSelector()" +
                                ".resourceId(\"com.stratis.estaffing:id/loginButtonInit\"));"
                        )
                );
            } catch (Exception ignored) {
            }

            if (loginButton == null) {
                try {
                    loginButton = driver.findElement(
                            AppiumBy.androidUIAutomator(
                                    "new UiScrollable(new UiSelector().scrollable(true))" +
                                    ".scrollIntoView(new UiSelector()" +
                                    ".textContains(\"Log into my account\"));"
                            )
                    );
                } catch (Exception ignored) {
                }
            }

            if (loginButton == null) {
                loginButton = pollForElement(LoginObjectsAndroid.LOGIN_BUTTON_BY_ID, 6);
            }

            if (loginButton == null) {
                loginButton = pollForElement(LoginObjectsAndroid.LOGIN_BUTTON_BY_XPATH, 6);
            }

            if (loginButton != null) {
                safeClick(loginButton);
                return true;
            }
        } catch (Exception e) {
            System.out.println("Android login click failed: " + e.getMessage());
        }
        return false;
    }

    private boolean tryFillIOSNative(String username, String password) {
        try {
            WebElement usernameField = pollForElement(LoginObjectsIOS.USERNAME_CLASS_CHAIN, 10);
            WebElement passwordField = pollForElement(LoginObjectsIOS.PASSWORD_CLASS_CHAIN, 10);

            if (usernameField == null) {
                List<WebElement> textFields = driver.findElements(LoginObjectsIOS.TEXT_FIELDS);
                if (!textFields.isEmpty()) {
                    usernameField = textFields.get(0);
                }
            }

            if (passwordField == null) {
                List<WebElement> secureFields = driver.findElements(LoginObjectsIOS.SECURE_TEXT_FIELDS);
                if (!secureFields.isEmpty()) {
                    passwordField = secureFields.get(0);
                }
            }

            if (usernameField != null && passwordField != null) {
                typeInto(usernameField, username);
                typeInto(passwordField, password);
                hideKeyboard();
                return true;
            }
        } catch (Exception e) {
            System.out.println("iOS native fill failed: " + e.getMessage());
        }
        return false;
    }

    private boolean tryClickIOSLoginNative() {
        try {
            WebElement loginButton = pollForElement(LoginObjectsIOS.LOGIN_BUTTON_EXACT, 8);

            if (loginButton == null) {
                loginButton = pollForElement(LoginObjectsIOS.LOGIN_BUTTON_CONTAINS, 8);
            }

            if (loginButton != null) {
                safeClick(loginButton);
                return true;
            }
        } catch (Exception e) {
            System.out.println("iOS login click failed: " + e.getMessage());
        }
        return false;
    }

    private boolean tryFillWebView(String username, String password) {
        try {
            WebElement usernameField = pollForElement(
                    By.cssSelector("input[placeholder*='username' i], input[name*='username' i], input[type='email']"),
                    8
            );

            WebElement passwordField = pollForElement(
                    By.cssSelector("input[type='password'], input[placeholder*='password' i]"),
                    8
            );

            if (usernameField != null && passwordField != null) {
                safeType(usernameField, username);
                safeType(passwordField, password);
                return true;
            }
        } catch (Exception e) {
            System.out.println("WebView fill failed: " + e.getMessage());
        }
        return false;
    }

    private boolean tryClickLoginWebView() {
        try {
            WebElement loginButton = pollForElement(
                    By.cssSelector("button[type='submit'], input[type='submit']"),
                    6
            );

            if (loginButton == null) {
                loginButton = pollForElement(
                        By.xpath("//button[contains(.,'Log') or contains(.,'Login') or contains(.,'Sign in')]"),
                        6
                );
            }

            if (loginButton != null) {
                safeClick(loginButton);
                return true;
            }
        } catch (Exception e) {
            System.out.println("WebView login click failed: " + e.getMessage());
        }
        return false;
    }

    private boolean tryPerfectoVisualLogin(String username, String password) {
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("content", "Username");
            driver.executeScript("mobile:checkpoint:text", params);

            params.clear();
            params.put("label", "Username");
            driver.executeScript("mobile:button-text:click", params);

            Map<String, Object> typeParams = new HashMap<>();
            typeParams.put("text", username);
            driver.executeScript("mobile:type", typeParams);

            params.clear();
            params.put("label", "Password");
            driver.executeScript("mobile:button-text:click", params);

            typeParams.clear();
            typeParams.put("text", password);
            driver.executeScript("mobile:type", typeParams);

            params.clear();
            params.put("label", "Log into my account");
            driver.executeScript("mobile:button-text:click", params);

            return true;
        } catch (Exception e) {
            System.out.println("Perfecto visual login failed: " + e.getMessage());
            return false;
        }
    }

    public boolean isLoginPageDisplayed() {
        try {
            switchToNative();

            if (isAndroid()) {
                List<WebElement> editTexts = driver.findElements(LoginObjectsAndroid.GENERIC_EDIT_TEXTS);
                return editTexts != null && !editTexts.isEmpty();
            } else {
                List<WebElement> textFields = driver.findElements(LoginObjectsIOS.TEXT_FIELDS);
                List<WebElement> secureFields = driver.findElements(LoginObjectsIOS.SECURE_TEXT_FIELDS);
                return textFields != null && !textFields.isEmpty()
                        && secureFields != null && !secureFields.isEmpty();
            }
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isLoginSuccessful() {
        sleep(3000);
        return !isLoginPageDisplayed();
    }

    private void typeInto(WebElement element, String text) {
        element.click();
        try {
            element.clear();
        } catch (Exception ignored) {
        }
        element.sendKeys(text);
    }
}