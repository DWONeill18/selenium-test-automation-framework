package com.example.tests.accessibility;

import com.example.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

/** Focused accessibility checks for names and keyboard access on core controls. */
public class AccessibilityChecksTest extends BaseTest {

    @Test
    public void loginFieldsHaveProgrammaticLabelsAndAccessibleNames() {
        WebElement username = driver.findElement(By.id("username"));
        WebElement password = driver.findElement(By.id("password"));

        Assert.assertEquals(driver.findElement(By.cssSelector("label[for='username']")).getText(), "Username");
        Assert.assertEquals(driver.findElement(By.cssSelector("label[for='password']")).getText(), "Password");
        Assert.assertEquals(username.getAttribute("id"), "username");
        Assert.assertEquals(password.getAttribute("id"), "password");
    }

    @Test
    public void loginCanBeCompletedUsingKeyboard() {
        WebElement username = driver.findElement(By.id("username"));
        WebElement password = driver.findElement(By.id("password"));
        WebElement login = driver.findElement(By.cssSelector("[data-testid='login-btn']"));

        username.click();
        username.sendKeys(Keys.TAB);
        Assert.assertEquals(driver.switchTo().activeElement().getAttribute("id"), "password");
        password.sendKeys(Keys.TAB);
        Assert.assertEquals(driver.switchTo().activeElement().getAttribute("data-testid"), "login-btn");
        login.sendKeys(Keys.ENTER);
        Assert.assertEquals(loginPage.getErrorMessage(), "Login failed",
                "The focused login button should activate with Enter");
    }
}
