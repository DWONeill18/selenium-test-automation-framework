package com.example.pages;

import com.example.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

import static com.example.utils.DropDownUtility.getSelectedOption;
import static com.example.utils.DropDownUtility.selectByVisibleText;
import static com.example.utils.GetUtility.getAttribute;
import static com.example.utils.GetUtility.getText;

public class SearchPage extends BasePage {
    private final PageNavigation navigation;

    public SearchPage(WebDriver driver) {
        super(driver);
        this.navigation = new PageNavigation(driver);
    }

    private final By searchInput = By.id("search-input");
    private final By categoryDropdown = By.id("category-select");
    private final By statusDropdown = By.id("status-select");
    private final By searchButton = By.id("search-button");
    private final By clearButton = By.id("clear-search-button");
    private final By resultsCount = By.id("result-count");
    private final By resultsTable = By.id("search-results-table");
    private final By resultRows = By.cssSelector("#search-results-table tbody tr");
    private final By noResults = By.id("no-results");

    private final By pageHeader = By.cssSelector("h2");
    private final By formHeader = By.cssSelector("h4");

    public String getSearchPageHeader() {
        return getText(driver, pageHeader);
    }

    public String getFormHeader() {
        return getText(driver, formHeader);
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

    public FramesPage clickFramesPageButton() {
        return navigation.openFrames();
    }

    public LoginPage clickLogoutButton() {
        return navigation.logout();
    }

    public void clickSearchButton() {
        scroll(searchButton);
        click(searchButton);
        waitUntil(d -> {
            WebElement count = d.findElement(resultsCount);
            if (!count.isDisplayed()) return false;
            String countText = count.getText().replaceAll("\\D+", "");
            if (countText.isEmpty()) return false;
            int resultCount = Integer.parseInt(countText);
            return resultCount == 0
                    ? d.findElements(noResults).stream().anyMatch(WebElement::isDisplayed)
                    : d.findElements(resultRows).size() == resultCount;
        });
    }

    public void clickClearButton() {
        scroll(clearButton);
        click(clearButton);
        waitUntil(d -> d.findElement(searchInput).getAttribute("value").isEmpty()
                && d.findElement(statusDropdown).getAttribute("value").equals("All"));
    }

    public void searchForText(String searchText) {
        set(searchInput, searchText);
    }

    public void selectCategory(String category) {
        selectByVisibleText(driver, categoryDropdown, category);
    }

    public void selectStatus(String status) {
        selectByVisibleText(driver, statusDropdown, status);
    }

    public String getSearchTerm() {
        return getAttribute(driver, searchInput, "value");
    }

    public String getCategoryOption() {
        return getSelectedOption(driver, categoryDropdown);
    }

    public String getStatusOption() {
        return getSelectedOption(driver, statusDropdown);
    }

    public int getResultsCount() {
        waitForVisible(resultsCount);
        return Integer.parseInt(getText(driver, resultsCount).replaceAll("\\D+", ""));
    }

    public List<String> getSearchResults() {
        waitForVisible(resultsCount);
        return driver.findElements(resultRows)
                .stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public String getResultsTable() {
        waitForVisible(resultsTable);
        return getText(driver, resultsTable);
    }

    public String getNoResultsMessage() {
        waitForVisible(noResults);
        return getText(driver, noResults);
    }
}
