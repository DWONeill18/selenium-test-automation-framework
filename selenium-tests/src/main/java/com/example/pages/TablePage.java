package com.example.pages;

import com.example.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static com.example.utils.GetUtility.getText;
import static com.example.utils.SwitchToUtility.acceptAlert;
import static com.example.utils.SwitchToUtility.dismissAlert;
import static com.example.utils.SwitchToUtility.setAlertText;

public class TablePage extends BasePage {
    private final PageNavigation navigation;

    public TablePage(WebDriver driver) {
        super(driver);
        this.navigation = new PageNavigation(driver);
    }

    private final By tablePageHeader = By.cssSelector("h2");
    private final By previousButton = By.xpath("//button[normalize-space()='Prev']");
    private final By nextButton = By.xpath("//button[normalize-space()='Next']");
    private final By pageIndicator = By.xpath("//button[normalize-space()='Prev']/following-sibling::span[1]");

    public String getTableHeaderText() {
        return getText(driver, tablePageHeader);
    }

    public AdminPage clickAdminPageButton() {
        return navigation.openAdmin();
    }

    public boolean isAdminPageButtonEnabled() {
        return navigation.isAdminButtonEnabled();
    }

    public boolean isPreviousButtonEnabled() {
        return find(previousButton).isEnabled();
    }

    public boolean isNextButtonEnabled() {
        return find(nextButton).isEnabled();
    }

    public String getPageIndicatorText() {
        return getText(driver, pageIndicator);
    }

    public void clickPreviousButton() {
        String oldPage = getPageIndicatorText();
        scroll(previousButton);
        click(previousButton);
        waitUntil(d -> !d.findElement(pageIndicator).getText().equals(oldPage));
    }

    public void clickNextButton() {
        String oldPage = getPageIndicatorText();
        scroll(nextButton);
        click(nextButton);
        waitUntil(d -> !d.findElement(pageIndicator).getText().equals(oldPage));
    }

    public SearchPage clickSearchPageButton() {
        return navigation.openSearch();
    }

    public FormPage clickFormPageButton() {
        return navigation.openForm();
    }

    public ProgressPage clickProgressPageButton() {
        return navigation.openProgress();
    }

    public FramesPage clickFramesPageButton() {
        return navigation.openFrames();
    }

    public LoginPage clickLogoutButton() {
        return navigation.logout();
    }

    private By rowById(String id) {
        return By.xpath("//tr[td[normalize-space()='" + id + "']]");
    }

    private WebElement getRowById(String id) {
        return waitForVisible(rowById(id));
    }

    public String getUsernameById(String id) {
        return getRowById(id)
                .findElement(By.xpath("./td[2]"))
                .getText();
    }

    public String getStatusById(String id) {
        return getRowById(id)
                .findElement(By.xpath("./td[3]"))
                .getText();
    }

    public void editUser(String id, String username, String status) {
        getRowById(id)
                .findElement(By.xpath(".//button[text()='Edit']"))
                .click();
        setAlertText(driver, username);
        acceptAlert(driver);

        if (!isAlertPresent()) {
            return;
        }

        setAlertText(driver, status);
        acceptAlert(driver);
    }

    private boolean isAlertPresent() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
            wait.until(ExpectedConditions.alertIsPresent());
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void cancelUsernameEdit(String id) {
        getRowById(id)
                .findElement(By.xpath(".//button[text()='Edit']"))
                .click();
        dismissAlert(driver);
    }

    public void cancelStatusEdit(String id, String username) {
        getRowById(id)
                .findElement(By.xpath(".//button[text()='Edit']"))
                .click();
        setAlertText(driver, username);
        acceptAlert(driver);
        dismissAlert(driver);
    }

    public void deleteUser(String id) {
        getRowById(id)
                .findElement(By.xpath(".//button[normalize-space()='Delete']"))
                .click();
        waitUntil(d -> d.findElements(rowById(id)).isEmpty());
    }


    public boolean userExists(String id) {
        return !driver.findElements(rowById(id)).isEmpty();
    }
}

