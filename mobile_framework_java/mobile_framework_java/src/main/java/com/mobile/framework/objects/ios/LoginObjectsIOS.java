package com.mobile.framework.objects.ios;

import org.openqa.selenium.By;

import io.appium.java_client.AppiumBy;

public class LoginObjectsIOS {

    private LoginObjectsIOS() {
    }

    public static final By USERNAME_CLASS_CHAIN = AppiumBy.iOSClassChain(
            "**/XCUIElementTypeTextField[`value CONTAINS[c] 'Please enter your username' " +
            "OR value CONTAINS[c] 'username'`]"
    );

    public static final By PASSWORD_CLASS_CHAIN = AppiumBy.iOSClassChain(
            "**/XCUIElementTypeSecureTextField[`value CONTAINS[c] 'Please enter your password' " +
            "OR value CONTAINS[c] 'password'`]"
    );

    public static final By TEXT_FIELDS = AppiumBy.className("XCUIElementTypeTextField");
    public static final By SECURE_TEXT_FIELDS = AppiumBy.className("XCUIElementTypeSecureTextField");

    public static final By LOGIN_BUTTON_EXACT = AppiumBy.iOSNsPredicateString(
            "(type == 'XCUIElementTypeButton' OR type == 'XCUIElementTypeOther') AND " +
            "(label == 'Log into my account' OR name == 'Log into my account')"
    );

    public static final By LOGIN_BUTTON_CONTAINS = AppiumBy.iOSNsPredicateString(
            "(type == 'XCUIElementTypeButton' OR type == 'XCUIElementTypeOther') AND " +
            "(label CONTAINS[c] 'Log into' OR name CONTAINS[c] 'Log into')"
    );
}