package com.example.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class GetUtility {
    public static String getText(WebDriver driver, By locator) {
        return driver.findElement(locator).getText();
    }

    public static String getAttribute(WebDriver driver, By locator, String name) {
        return driver.findElement(locator).getDomAttribute(name);
    }

    public static String getURL(WebDriver driver) {
        return driver.getCurrentUrl();
    }
}
