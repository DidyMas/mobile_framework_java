package com.mobile.framework.objects.android;

import org.openqa.selenium.By;

public class LoginObjectsAndroid {

    private LoginObjectsAndroid() {
    }

    public static final By USERNAME_BY_XPATH = By.xpath(
            "//android.widget.EditText[contains(@resource-id,'username') " +
            "or contains(@text,'Username') or contains(@hint,'Username')]"
    );

    public static final By PASSWORD_BY_XPATH = By.xpath(
            "//android.widget.EditText[contains(@resource-id,'password') " +
            "or contains(@text,'Password') or contains(@hint,'Password')]"
    );

    public static final By GENERIC_EDIT_TEXTS = By.className("android.widget.EditText");

    public static final By LOGIN_BUTTON_BY_ID = By.id("com.stratis.estaffing:id/loginButtonInit");

    public static final By LOGIN_BUTTON_BY_XPATH = By.xpath(
            "//*[contains(@text,'Log into my account') " +
            "or contains(@content-desc,'Log into my account')]"
    );
}