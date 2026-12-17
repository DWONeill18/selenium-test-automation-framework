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

    private By searchBox = By.id("nav-search");
    private By searchInput = By.id("search-input");
    private By categoryDropdown = By.id("category-select");
    private By statusDropdown = By.id("status-select");
    private By searchButton = By.id("search-button");
    private By clearButton = By.id("clear-search-button");
    private By searchResults = By.id("search-results");
    private By resultsCount = By.id("result-count");
    private By resultsTable = By.id("search-results-table");
    private By resultRows = By.cssSelector("#search-results-table tbody tr");
    private By noResults = By.id("no-results");
    private By searchResult1 = By.id("search-result-1");
    private By searchResult2 = By.id("search-result-2");

    private By pageHeader = By.xpath("//*[@id=\"root\"]/div/div/h2");
    private By formHeader = By.xpath("//*[@id=\"root\"]/div/div/div[1]/h4");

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
    }

    public void clickClearButton() {
        scroll(clearButton);
        click(clearButton);
    }

    public void searchForText(String searchText) {
        scroll(searchBox);
        set(searchInput, searchText);
        click(searchInput);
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
        return Integer.parseInt(getText(driver, resultsCount).replaceAll("\\D+", ""));
    }

    public List<String> getSearchResults() {
        return driver.findElements(resultRows)
                .stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public String getResultsTable() {
        return getText(driver, resultsTable);
    }

    public String getNoResultsMessage() {
        return getText(driver, noResults);
    }
}
