package com.example.base;

import com.example.pages.LoginPage;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.By;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Date;
import java.util.List;
import java.time.Duration;
import java.util.logging.Level;


public class BaseTest {

    protected WebDriver driver;
    protected LoginPage loginPage;
    private String baseUrl = System.getProperty("baseUrl", "http://localhost:3000");


    @BeforeMethod
    public void loadApplication() {
        String browser = System.getProperty("browser", "chrome").toLowerCase();
        boolean headless = Boolean.parseBoolean(System.getProperty("headless",
                System.getenv("GITHUB_ACTIONS") == null ? "false" : "true"));

        switch (browser) {
            case "chrome" -> {
                ChromeOptions options = new ChromeOptions();
                options.setPageLoadStrategy(PageLoadStrategy.EAGER);
                options.addArguments("--window-size=1920,1080");
                LoggingPreferences loggingPreferences = new LoggingPreferences();
                loggingPreferences.enable(LogType.BROWSER, Level.ALL);
                options.setCapability("goog:loggingPrefs", loggingPreferences);
                if (headless) {
                    options.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage");
                }
                driver = new ChromeDriver(options);
            }
            case "firefox" -> {
                FirefoxOptions options = new FirefoxOptions();
                options.setPageLoadStrategy(PageLoadStrategy.EAGER);
                options.addArguments("--width=1920", "--height=1080");
                if (headless) options.addArguments("-headless");
                driver = new FirefoxDriver(options);
            }
            default -> throw new IllegalArgumentException("Unsupported browser: " + browser + ". Use chrome or firefox.");
        }
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(10));

        driver.get(baseUrl);
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("[data-testid='username']")));
        loginPage = new LoginPage(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void takeFailedResultScreenshot(ITestResult testResult) {
        try {
            if (ITestResult.FAILURE == testResult.getStatus() && driver != null) {
                File destination = captureScreenshot(testResult.getName());
                System.out.println("Screenshot located at: " + destination.getAbsolutePath());
                File browserLog = captureBrowserLogs(testResult.getName());
                if (browserLog != null) {
                    System.out.println("Browser log located at: " + browserLog.getAbsolutePath());
                }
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

    private File captureBrowserLogs(String testName) {
        try {
            List<LogEntry> entries = driver.manage().logs().get(LogType.BROWSER).getAll();
            File destination = new File(getFailureArtifactsDirectory(), safeFileName(testName) + "-browser.log");
            try (BufferedWriter writer = Files.newBufferedWriter(destination.toPath(), StandardCharsets.UTF_8)) {
                for (LogEntry entry : entries) {
                    writer.write(new Date(entry.getTimestamp()) + " " + entry.getLevel() + " " + entry.getMessage());
                    writer.newLine();
                }
            }
            return destination;
        } catch (RuntimeException | IOException exception) {
            System.err.println("Unable to capture browser logs for " + testName + ": " + exception.getMessage());
            return null;
        }
    }

    private File getFailureArtifactsDirectory() {
        File directory = new File(System.getProperty("user.dir"),
                "target/failure-artifacts/" + safeFileName(System.getProperty("browser", "chrome")));
        if (!directory.exists() && !directory.mkdirs()) {
            throw new RuntimeException("Unable to create failure artifacts directory: " + directory.getAbsolutePath());
        }
        return directory;
    }

    private String safeFileName(String name) {
        return name.replaceAll("[^a-zA-Z0-9._-]", "_");
    }

}
