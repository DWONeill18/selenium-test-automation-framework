package com.example.pages;

import com.example.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static com.example.utils.GetUtility.getText;

public class AdminPage extends BasePage {
    private final PageNavigation navigation;

    public AdminPage(WebDriver driver) {
        super(driver);
        this.navigation = new PageNavigation(driver);
    }

    private By adminPageHeader = By.xpath("//*[@id=\"root\"]/div/div/h2");
    private By adminRestrictedText = By.xpath("//*[@id='root']/div/div/div");

    public String getAdminHeaderText() {
        return getText(driver, adminPageHeader);
    }

    public String getAdminRestrictedText() {
        return getText(driver, adminRestrictedText);
    }

    public TablePage clickTablePageButton() {
        return navigation.openTable();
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
}
