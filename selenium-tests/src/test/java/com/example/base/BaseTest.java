package com.example.base;

import com.example.pages.LoginPage;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.By;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.IOException;
import java.time.Duration;


public class BaseTest {

    protected WebDriver driver;
    protected BasePage basePage;
    protected LoginPage loginPage;
    private String baseUrl = System.getProperty("baseUrl", "http://localhost:3000");


    @BeforeMethod
    public void loadApplication() {
        ChromeOptions options = new  ChromeOptions();
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        options.addArguments("--window-size=1920,1080");
        if (System.getenv("GITHUB_ACTIONS") != null) {
            options.addArguments("--headless=new");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
        }

        driver = new ChromeDriver(options);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(10));

        driver.get(baseUrl);
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("[data-testid='username']")));
        basePage = new BasePage(driver);
        loginPage = new LoginPage(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void takeFailedResultScreenshot(ITestResult testResult) {
        try {
            if (ITestResult.FAILURE == testResult.getStatus() && driver != null) {
                File destination = captureScreenshot(testResult.getName());
                System.out.println("Screenshot located at: " + destination.getAbsolutePath());
            }
        } finally {
            if (driver != null) {
                driver.quit();
                driver = null;
            }
        }
    }

    protected File captureScreenshot(String screenshotName) {
        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File source =  screenshot.getScreenshotAs(OutputType.FILE);
        File destination = getScreenshotFile(screenshotName);
        File parentDirectory = destination.getParentFile();

        if (!parentDirectory.exists() && !parentDirectory.mkdirs()) {
            throw new RuntimeException("Unable to create screenshot directory: " + parentDirectory.getAbsolutePath());
        }

        try {
            FileHandler.copy(source, destination);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return destination;
    }

    protected File getScreenshotFile(String screenshotName) {
        return new File(System.getProperty("user.dir") +
                "/resources/screenshots/(" +
                java.time.LocalDate.now() + ")" +
                screenshotName + ".png");
    }

}
