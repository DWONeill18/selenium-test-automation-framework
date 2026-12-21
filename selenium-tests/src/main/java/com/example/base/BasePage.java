package com.example.base;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    private static final Duration DEFAULT_WAIT = Duration.ofSeconds(10);

    protected final WebDriver driver;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
    }

    protected WebElement find(By locator) {
        return waitForVisible(locator);
    }

    protected void set(By locator, String text) {
        find(locator).clear();
        find(locator).sendKeys(text);
    }

    public void waitForElementToBeVisible(By locator, int time) {
        waitForVisible(locator, Duration.ofSeconds(time));
    }

    public void waitForElementToBeClickable(By locator, int time) {
        waitForClickable(locator, Duration.ofSeconds(time));
    }

    protected WebElement waitForVisible(By locator) {
        return waitForVisible(locator, DEFAULT_WAIT);
    }

    protected WebElement waitForVisible(By locator, Duration timeout) {
        return new WebDriverWait(driver, timeout)
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitForClickable(By locator) {
        return waitForClickable(locator, DEFAULT_WAIT);
    }

    protected WebElement waitForClickable(By locator, Duration timeout) {
        return new WebDriverWait(driver, timeout)
                .until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void waitUntil(java.util.function.Function<WebDriver, ?> condition) {
        new WebDriverWait(driver, DEFAULT_WAIT).until(condition);
    }

    public void scroll(By locator) {
        WebElement element = waitForClickable(locator);

        // scroll to centre
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                element
        );
    }

    public void click(By locator) {
        waitForClickable(locator).click();
    }

}
