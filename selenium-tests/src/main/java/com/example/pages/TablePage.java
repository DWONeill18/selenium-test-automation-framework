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

    private By tablePageHeader = By.xpath("//*[@id=\"root\"]/div/div/h2");

    private By previousButton = By.xpath("//button[text()='Prev']");
    private By nextButton = By.xpath("//button[text()='Next']");
    private By pageIndicator = By.xpath("//button[text()='Prev']/following-sibling::span");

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
        scroll(previousButton);
        click(previousButton);
    }

    public void clickNextButton() {
        scroll(nextButton);
        click(nextButton);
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
        return driver.findElement(rowById(id));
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
                .findElement(By.xpath(".//button[text()='Delete']"))
                .click();
    }


    public boolean userExists(String id) {
        return !driver.findElements(
                By.xpath("//tr[td[normalize-space()='" + id + "']]")
        ).isEmpty();
    }
}

