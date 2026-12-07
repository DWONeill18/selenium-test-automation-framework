package com.example.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SwitchToUtility {
    private static WebDriver.TargetLocator switchTo(WebDriver driver) {
        return driver.switchTo();
    }

    public static String getAlertText(WebDriver driver) {
        return switchTo(driver).alert().getText();
    }

    public static void acceptAlert(WebDriver driver) {
        switchTo(driver).alert().accept();
    }

    public static void dismissAlert(WebDriver driver) {
        switchTo(driver).alert().dismiss();
    }

    public static void setAlertText(WebDriver driver, String t) {
        switchTo(driver).alert().sendKeys(t);
    }

    public static void switchToFrameByElement(WebDriver driver, WebElement element) {
        switchTo(driver).frame(element);
    }

    public static void switchToDefaultContent(WebDriver driver) {
        switchTo(driver).defaultContent();
    }
}
