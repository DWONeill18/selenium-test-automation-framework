package com.example.pages;

import com.example.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static com.example.utils.GetUtility.getText;
import static com.example.utils.SwitchToUtility.switchToDefaultContent;
import static com.example.utils.SwitchToUtility.switchToFrameByElement;

public class FramesPage extends BasePage {
    private final PageNavigation navigation;

    public FramesPage(WebDriver driver) {
        super(driver);
        this.navigation = new PageNavigation(driver);
    }

    private By pageHeader = By.xpath("//*[@id=\"root\"]/div/section/h2");
    private By mainFrameHeader = By.cssSelector("[data-testid='main-frame']");
    private By textInMainFrame = By.cssSelector("[data-testid='main-frame'] p");
    private By iFrameOne = By.cssSelector("[data-testid='frame-one']");
    private By iFrameTwo = By.cssSelector("[data-testid='frame-two']");
    // The child documents are plain srcDoc HTML and do not define data-testid attributes.
    private By textInFrameOne = By.cssSelector("body p");
    private By textInFrameTwo = By.cssSelector("body p");

    public String getFramesPageHeader() {
        return getText(driver, pageHeader);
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

    public ProgressPage clickProgressPageButton() {
        return navigation.openProgress();
    }

    public SearchPage clickSearchPageButton() {
        return navigation.openSearch();
    }

    public LoginPage clickLogoutButton() {
        return navigation.logout();
    }

    public void switchToFrameOne() {
        switchToFrameByElement(driver, find(iFrameOne));
    }

    public void switchToFrameTwo() {
        switchToFrameByElement(driver, find(iFrameTwo));
    }

    public String getTextInMainFrame() {

        String mainFrameText = find(textInMainFrame).getText();
        System.out.println("Main Frame Text: " + mainFrameText);
        switchToDefaultContent(driver);
        return mainFrameText;
    }

    public String getTextInFrameOne() {
        switchToFrameOne();
        String frameOneText = find(textInFrameOne).getText();
        System.out.println("FrameOne Text: " + frameOneText);
        switchToDefaultContent(driver);
        return frameOneText;
    }

    public String getTextInFrameTwo() {
        switchToFrameTwo();
        String frameTwoText = find(textInFrameTwo).getText();
        System.out.println("FrameTwo Text: " + frameTwoText);
        switchToDefaultContent(driver);
        return frameTwoText;
    }

}
