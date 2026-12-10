package com.example.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownUtility {
    private static Select findDropDown(WebDriver driver, By locator) {
        return new Select(driver.findElement(locator));
    }

    public static void selectByVisibleText(WebDriver driver, By locator, String text) {
        findDropDown(driver, locator).selectByVisibleText(text);
    }

    public static void selectByValue(WebDriver driver, By locator, String value) {
        findDropDown(driver, locator).selectByValue(value);
    }

    public static void selectByIndex(WebDriver driver, int index, By locator) {
        findDropDown(driver, locator).selectByIndex(index);
    }

    public static String getSelectedOption(WebDriver driver, By locator) {
        return findDropDown(driver, locator).getFirstSelectedOption().getText();
    }

    public static boolean isOptionSelected(WebDriver driver, By locator, String expectedOption) {
        return getSelectedOption(driver, locator).equals(expectedOption);
    }
}
