package com.example.pages;

import com.example.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static com.example.utils.DropDownUtility.getSelectedOption;
import static com.example.utils.DropDownUtility.selectByVisibleText;
import static com.example.utils.SwitchToUtility.acceptAlert;
import static com.example.utils.SwitchToUtility.getAlertText;
import static com.example.utils.GetUtility.getText;

public class FormPage extends BasePage {
    public FormPage(WebDriver driver) {
        super(driver);
    }

    private By adminPageMenuButton = By.cssSelector("[data-testid='nav-admin']");
    private By logoutMenuButton = By.cssSelector("[data-testid='logout']");
    private By tablePageMenuButton = By.cssSelector("[data-testid='nav-table']");
    private By searchPageMenuButton = By.cssSelector("[data-testid='nav-search']");
    private By formPageMenuButton = By.cssSelector("[data-testid='nav-form']");
    private By progressPageMenuButton = By.cssSelector("[data-testid='nav-progress']");
    private By framesPageMenuButton = By.cssSelector("[data-testid='nav-frames']");

    private By formHeader = By.xpath("//*[@id=\"root\"]/div/div/h2");

    private By browserAlertCheckBox = By.cssSelector("[data-testid='toggle-alert']");

    private By lowPriorityRadioButton = By.xpath("//label[contains(.,'low')]//input[@type='radio']");
    private By mediumPriorityRadioButton = By.xpath("//label[contains(.,'medium')]//input[@type='radio']");
    private By highPriorityRadioButton = By.xpath("//label[contains(.,'high')]//input[@type='radio']");

    private By sportsCheckBox = By.xpath("//label[contains(.,'Sports')]//input[@type='checkbox']");
    private By codingCheckBox = By.xpath("//label[contains(.,'Coding')]//input[@type='checkbox']");
    private By musicCheckBox = By.xpath("//label[contains(.,'Music')]//input[@type='checkbox']");

    private By countryDropdown = By.xpath("//h4[contains(.,'Country')]/following::select[1]");

    private By submitButton = By.xpath("//button[text()='Submit']");

    private By formSubmissionText = By.xpath("//div[@data-testid='form-success']");

    private By fakeElement = By.id("fake-id");
    private By restrictedContent = By.xpath("//*[normalize-space()='Restricted admin content']");

    public AdminPage clickAdminPageButton() {
        scroll(adminPageMenuButton);
        click(adminPageMenuButton);
        return new AdminPage(driver);
    }

    public boolean isAdminPageButtonEnabled() {
        return find(adminPageMenuButton).isEnabled();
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

    public String getFormHeaderText() {
        return getText(driver, formHeader);
    }

    public void clickBrowserAlertCheckBox() {
        if (!find(browserAlertCheckBox).isSelected()) {
            waitForElementToBeClickable(browserAlertCheckBox, 5);
            scroll(browserAlertCheckBox);
            click(browserAlertCheckBox);
        }
    }

    public void unclickBrowserAlertCheckBox() {
        if (find(browserAlertCheckBox).isSelected()) {
            waitForElementToBeClickable(browserAlertCheckBox, 5);
            scroll(browserAlertCheckBox);
            click(browserAlertCheckBox);
        }
    }

    public String getSubmissionText() {
        return getText(driver, formSubmissionText);
    }

    public boolean isSubmissionTextDisplayed() {
        return !driver.findElements(formSubmissionText).isEmpty();
    }

    public boolean waitUntilSubmissionTextIsHidden() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
            return wait.until(ExpectedConditions.invisibilityOfElementLocated(formSubmissionText));
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isBrowserAlertPresent() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(1));
            wait.until(ExpectedConditions.alertIsPresent());
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isBrowserAlertCheckBoxSelected() {
        return find(browserAlertCheckBox).isSelected();
    }

    public void clickLowPriorityRadioButton() {
        scroll(lowPriorityRadioButton);
        click(lowPriorityRadioButton);
    }

    public void clickMediumPriorityRadioButton() {
        scroll(mediumPriorityRadioButton);
        click(mediumPriorityRadioButton);
    }

    public void clickHighPriorityRadioButton() {
        scroll(highPriorityRadioButton);
        click(highPriorityRadioButton);
    }

    public boolean isLowPriorityButtonSelected() {
        return find(lowPriorityRadioButton).isSelected();
    }

    public boolean isMediumPriorityRadioButtonSelected() {
        return find(mediumPriorityRadioButton).isSelected();
    }

    public boolean isHighPriorityRadioButtonSelected() {
        return find(highPriorityRadioButton).isSelected();
    }

    public void clickSportCheckBox() {
        if (!find(sportsCheckBox).isSelected()) {
            waitForElementToBeClickable(sportsCheckBox, 5);
            scroll(sportsCheckBox);
            click(sportsCheckBox);
        }
    }

    public void unclickSportCheckBox() {
        if (find(sportsCheckBox).isSelected()) {
            waitForElementToBeClickable(sportsCheckBox, 5);
            scroll(sportsCheckBox);
            click(sportsCheckBox);
        }
    }

    public void clickCodingCheckBox() {
        if (!find(codingCheckBox).isSelected()) {
            waitForElementToBeClickable(codingCheckBox, 5);
            scroll(codingCheckBox);
            click(codingCheckBox);
        }
    }

    public void unclickCodingCheckBox() {
        if (find(codingCheckBox).isSelected()) {
            waitForElementToBeClickable(codingCheckBox, 5);
            scroll(codingCheckBox);
            click(codingCheckBox);
        }
    }

    public void clickMusicCheckBox() {
        if (!find(musicCheckBox).isSelected()) {
            waitForElementToBeClickable(musicCheckBox, 5);
            scroll(musicCheckBox);
            click(musicCheckBox);
        }
    }

    public void unclickMusicCheckBox() {
        if (find(musicCheckBox).isSelected()) {
            waitForElementToBeClickable(musicCheckBox, 5);
            scroll(musicCheckBox);
            click(musicCheckBox);
        }
    }

    public boolean isSportSelected() {
        return find(sportsCheckBox).isSelected();
    }

    public boolean isCodingSelected() {
        return find(codingCheckBox).isSelected();
    }

    public boolean isMusicSelected() {
        return find(musicCheckBox).isSelected();
    }

    public void selectUKFromDropDown() {
        selectByVisibleText(driver, countryDropdown, "UK");
    }

    public void selectUSFromDropDown() {
        selectByVisibleText(driver, countryDropdown, "USA");
    }

    public void selectIndiaFromDropDown() {
        selectByVisibleText(driver, countryDropdown, "India");
    }

    public boolean isCountrySelected(String country) {
        return getSelectedOption(driver, countryDropdown).equals(country);
    }

    public void clickSubmitButton() {
        scroll(submitButton);
        click(submitButton);
    }

    public String getBrowserAlertText() {
        return getAlertText(driver);
    }

    public void acceptBrowserAlert() {
        acceptAlert(driver);
    }

    public void clickFakeElement() {
        click(fakeElement);
    }
}
