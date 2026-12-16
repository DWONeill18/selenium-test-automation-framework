package com.example.pages;

import com.example.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Shared navigation menu available on authenticated pages. */
final class PageNavigation extends BasePage {
    private final By adminButton = By.cssSelector("[data-testid='nav-admin']");
    private final By logoutButton = By.cssSelector("[data-testid='logout']");
    private final By tableButton = By.cssSelector("[data-testid='nav-table']");
    private final By searchButton = By.cssSelector("[data-testid='nav-search']");
    private final By formButton = By.cssSelector("[data-testid='nav-form']");
    private final By progressButton = By.cssSelector("[data-testid='nav-progress']");
    private final By framesButton = By.cssSelector("[data-testid='nav-frames']");

    PageNavigation(WebDriver driver) {
        super(driver);
    }

    boolean isAdminButtonEnabled() {
        return find(adminButton).isEnabled();
    }

    AdminPage openAdmin() {
        clickMenuItem(adminButton);
        return new AdminPage(driver);
    }

    TablePage openTable() {
        clickMenuItem(tableButton);
        return new TablePage(driver);
    }

    SearchPage openSearch() {
        clickMenuItem(searchButton);
        return new SearchPage(driver);
    }

    FormPage openForm() {
        clickMenuItem(formButton);
        return new FormPage(driver);
    }

    ProgressPage openProgress() {
        clickMenuItem(progressButton);
        return new ProgressPage(driver);
    }

    FramesPage openFrames() {
        clickMenuItem(framesButton);
        return new FramesPage(driver);
    }

    LoginPage logout() {
        clickMenuItem(logoutButton);
        return new LoginPage(driver);
    }

    private void clickMenuItem(By locator) {
        scroll(locator);
        click(locator);
    }
}
