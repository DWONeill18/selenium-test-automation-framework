package com.example.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtility {

    private static final Duration POLLING_INTERVAL = Duration.ofMillis(250);

    public static FluentWait<WebDriver> webDriverWait(WebDriver driver, int seconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(seconds))
                .pollingEvery(POLLING_INTERVAL)
                .ignoring(StaleElementReferenceException.class);
    }

    private static FluentWait<WebDriver> fluentWait(WebDriver driver, int seconds) {
        return new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(seconds))
                .pollingEvery(POLLING_INTERVAL)
                .ignoring(NoSuchElementException.class, StaleElementReferenceException.class);
    }

    public static String fluentWaitUntilTextContains(WebDriver driver, int seconds, By locator, String expectedText) {
        FluentWait<WebDriver> wait = fluentWait(driver, seconds);
        return wait.until(webDriver -> {
            WebElement element = webDriver.findElement(locator);
            String text = element.getText();
            return text.contains(expectedText) ? text : null;
        });
    }

    public static String fluentWaitUntilIntermediatePercentage(WebDriver driver, int seconds, By locator) {
        FluentWait<WebDriver> wait = fluentWait(driver, seconds);
        return wait.until(webDriver -> {
            String text = webDriver.findElement(locator).getText().trim();
            try {
                int percentage = Integer.parseInt(text.replace("%", ""));
                return percentage > 0 && percentage < 100 ? text : null;
            } catch (NumberFormatException ignored) {
                return null;
            }
        });
    }

    public static void fluentWaitUntilText(WebDriver driver, int seconds, By locator, String expectedText) {
        FluentWait<WebDriver> fluentWait = fluentWait(driver, seconds);
        fluentWait.until(ExpectedConditions.textToBe(locator, expectedText));
    }

    public static void fluentWaitUntilVisible(WebDriver driver, int seconds, By locator) {
        FluentWait<WebDriver> fluentWait = fluentWait(driver, seconds);
        fluentWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static void fluentWaitUntilInvisible(WebDriver driver, int seconds, By locator) {
        fluentWait(driver, seconds).until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

}


