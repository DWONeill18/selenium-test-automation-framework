package com.example.pages;

import com.example.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

import static com.example.utils.GetUtility.getText;

public class AdminPage extends BasePage {
    public AdminPage(WebDriver driver) { super(driver); }

    private By logoutMenuButton = By.cssSelector("[data-testid='logout']");
    private By tablePageMenuButton = By.cssSelector("[data-testid='nav-table']");
    private By searchPageMenuButton = By.cssSelector("[data-testid='nav-search']");
    private By formPageMenuButton = By.cssSelector("[data-testid='nav-form']");
    private By progressPageMenuButton = By.cssSelector("[data-testid='nav-progress']");
    private By framesPageMenuButton = By.cssSelector("[data-testid='nav-frames']");

    private By adminPageHeader = By.xpath("//*[@id=\"root\"]/div/div/h2");
    private By adminRestrictedText = By.xpath("//*[@id='root']/div/div/div");
    private By restrictedContent = By.xpath("//*[normalize-space()='Restricted admin content']");

    public String getAdminHeaderText() {
        return getText(driver, adminPageHeader);
    }

    public String getAdminRestrictedText() {
        return getText(driver, adminRestrictedText);
    }

    public boolean isRestrictedContentDisplayed() {
        return !driver.findElements(restrictedContent).isEmpty();
    }

    public TablePage clickTablePageButton() {
        scroll(tablePageMenuButton);
        click(tablePageMenuButton);
        return new TablePage(driver);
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
}
