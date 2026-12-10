package com.example.pages;

import com.example.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static com.example.utils.GetUtility.getText;
import static com.example.utils.WaitUtility.fluentWaitUntilIntermediatePercentage;
import static com.example.utils.WaitUtility.fluentWaitUntilText;
import static com.example.utils.WaitUtility.fluentWaitUntilTextContains;
import static com.example.utils.WaitUtility.fluentWaitUntilVisible;

public class ProgressPage extends BasePage {
    public ProgressPage(WebDriver driver) {
        super(driver);
    }

    private final By progressHeader = By.xpath("/html/body/div/div/section/h2");

    private final By startProgressButton = By.cssSelector("[data-testid='start-progress']");
    private final By progressValue = By.cssSelector("[data-testid='progress-value']");

    private final By adminPageMenuButton = By.cssSelector("[data-testid='nav-admin']");
    private final By logoutMenuButton = By.cssSelector("[data-testid='logout']");
    private final By tablePageMenuButton = By.cssSelector("[data-testid='nav-table']");
    private final By formPageMenuButton = By.cssSelector("[data-testid='nav-form']");
    private final By searchPageMenuButton = By.cssSelector("[data-testid='nav-search']");
    private final By framesPageMenuButton = By.cssSelector("[data-testid='nav-frames']");


    public String getProgressPageHeader() {
        return getText(driver, progressHeader);
    }

    public AdminPage clickAdminPageButton() {
        scroll(adminPageMenuButton);
        click(adminPageMenuButton);
        return new AdminPage(driver);
    }

    public boolean isAdminPageButtonEnabled() {
        return find(adminPageMenuButton).isEnabled();
    }

    public TablePage clickTablePageButton() {
        scroll(tablePageMenuButton);
        click(tablePageMenuButton);
        return new TablePage(driver);
    }

    public FormPage clickFormPageButton() {
        scroll(formPageMenuButton);
        click(formPageMenuButton);
        return new FormPage(driver);
    }

    public FramesPage clickFramesPageButton() {
        scroll(framesPageMenuButton);
        click(framesPageMenuButton);
        return new FramesPage(driver);
    }

    public LoginPage clickLogoutButton() {
        scroll(logoutMenuButton);
        click(logoutMenuButton);
        return new LoginPage(driver);
    }

    public SearchPage clickSearchPageButton() {
        scroll(searchPageMenuButton);
        click(searchPageMenuButton);
        return new SearchPage(driver);
    }

    public void clickStartButton() {
        scroll(startProgressButton);
        click(startProgressButton);
    }

    public String getStartButtonTextBeforeClick() {
        return getText(driver, startProgressButton);
    }

    public String getStartButtonTextAfterClick() {
        return getText(driver, startProgressButton);
    }

    public String getStartButtonTextAt100Percent() {
        return getText(driver, startProgressButton);
    }

    public String waitForStartButtonTextToContain(int timeoutInSeconds, String text) {
        return fluentWaitUntilTextContains(driver, timeoutInSeconds, startProgressButton, text);
    }

    public String getProgressValue(int waitInSeconds) {
        fluentWaitUntilVisible(driver, waitInSeconds, progressValue);
        return getText(driver, progressValue);
    }

    public String waitForProgressToComplete(int timeoutInSeconds) {
        fluentWaitUntilText(driver, timeoutInSeconds, progressValue, "100%");
        return getText(driver, progressValue);
    }

    public String waitForIntermediateProgress(int timeoutInSeconds) {
        return fluentWaitUntilIntermediatePercentage(driver, timeoutInSeconds, progressValue);
    }
}


