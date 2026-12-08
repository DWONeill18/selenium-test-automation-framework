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
    public TablePage(WebDriver driver) {
        super(driver);
    }

    private By adminPageMenuButton = By.cssSelector("[data-testid='nav-admin']");
    private By logoutMenuButton = By.cssSelector("[data-testid='logout']");
    private By searchPageMenuButton = By.cssSelector("[data-testid='nav-search']");
    private By formPageMenuButton = By.cssSelector("[data-testid='nav-form']");
    private By progressPageMenuButton = By.cssSelector("[data-testid='nav-progress']");
    private By framesPageMenuButton = By.cssSelector("[data-testid='nav-frames']");

    private By tablePageHeader = By.xpath("//*[@id=\"root\"]/div/div/h2");

    private By previousButton = By.xpath("//button[text()='Prev']");
    private By nextButton = By.xpath("//button[text()='Next']");
    private By pageIndicator = By.xpath("//button[text()='Prev']/following-sibling::span");

    public String getTableHeaderText() {
        return getText(driver, tablePageHeader);
    }

    public AdminPage clickAdminPageButton() {
        scroll(adminPageMenuButton);
        click(adminPageMenuButton);
        return new AdminPage(driver);
    }

    public boolean isAdminPageButtonEnabled() {
        return find(adminPageMenuButton).isEnabled();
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
        scroll(searchPageMenuButton);
        click(searchPageMenuButton);
        return new SearchPage(driver);
    }

    public FormPage clickFormPageButton() {
        scroll(formPageMenuButton);
        click(formPageMenuButton);
        return new FormPage(driver);
    }

    public ProgressPage clickProgressPageButton() {
        scroll(progressPageMenuButton);
        click(progressPageMenuButton);
        return new ProgressPage(driver);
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

