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
    private final PageNavigation navigation;

    public ProgressPage(WebDriver driver) {
        super(driver);
        this.navigation = new PageNavigation(driver);
    }

    private final By progressHeader = By.xpath("/html/body/div/div/section/h2");

    private final By startProgressButton = By.cssSelector("[data-testid='start-progress']");
    private final By progressValue = By.cssSelector("[data-testid='progress-value']");


    public String getProgressPageHeader() {
        return getText(driver, progressHeader);
    }

    public AdminPage clickAdminPageButton() {
        return navigation.openAdmin();
    }

    public boolean isAdminPageButtonEnabled() {
        return navigation.isAdminButtonEnabled();
    }

    public TablePage clickTablePageButton() {
        return navigation.openTable();
    }

    public FormPage clickFormPageButton() {
        return navigation.openForm();
    }

    public FramesPage clickFramesPageButton() {
        return navigation.openFrames();
    }

    public LoginPage clickLogoutButton() {
        return navigation.logout();
    }

    public SearchPage clickSearchPageButton() {
        return navigation.openSearch();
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


