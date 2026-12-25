package com.example.tests.search;

import com.example.base.BaseTest;
import com.example.pages.SearchPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;

public class SearchTest extends BaseTest {

    @DataProvider(name = "searchTerms")
    public Object[][] searchTerms() {
        return new Object[][] {
                {"", 8, new String[] {}},
                {"maven", 1, new String[] {"Maven"}},
                {"  maven  ", 1, new String[] {"Maven"}},
                {"MaVeN", 1, new String[] {"Maven"}},
                {"testing", 3, new String[] {"Selenium WebDriver", "TestNG", "Page Object Model"}},
                {"frontend", 1, new String[] {"React"}},
                {"docker", 1, new String[] {"Docker"}},
                {"selenium", 1, new String[] {"Selenium WebDriver"}},
                {"testng", 1, new String[] {"TestNG"}},
                {"page object model", 1, new String[] {"Page Object Model"}},
                {"react", 1, new String[] {"React"}},
                {"java", 1, new String[] {"Java"}},
                {"Python", 0, new String[] {}}
        };
    }

    @Test(dataProvider = "searchTerms")
    public void searchTermDataCasesReturnExpectedResultsTest(String term, int expectedCount, String[] expectedResults) {
        SearchPage searchPage = openSearchPage();

        searchPage.searchForText(term);
        searchPage.clickSearchButton();

        Assert.assertEquals(searchPage.getResultsCount(), expectedCount, "Unexpected result count for term: " + term);
        Assert.assertEquals(searchPage.getSearchResults().size(), expectedCount);
        if (expectedCount == 0) {
            Assert.assertEquals(searchPage.getNoResultsMessage(), "No results found");
        } else {
            for (String expectedResult : expectedResults) {
                Assert.assertTrue(resultExists(searchPage, expectedResult),
                        "Expected result '" + expectedResult + "' for term: " + term);
            }
        }
    }

    @Test
    public void searchPageLoadedTest() {
        SearchPage searchPage = openSearchPage();

        Assert.assertEquals(searchPage.getSearchPageHeader(), "Search");
        Assert.assertEquals(searchPage.getFormHeader(), "Practice Search Form");
    }

    @Test
    public void allCategoriesSelectedShowsAllResultsTest() {
        SearchPage searchPage = openSearchPage();

        Assert.assertEquals(searchPage.getCategoryOption(), "All");
        Assert.assertEquals(searchPage.getResultsCount(), 8);
        Assert.assertEquals(searchPage.getSearchResults().size(), 8);
    }

    @Test
    public void searchDefaultsAreSelectedOnPageLoadTest() {
        SearchPage searchPage = openSearchPage();

        Assert.assertEquals(searchPage.getSearchTerm(), "");
        Assert.assertEquals(searchPage.getCategoryOption(), "All");
        Assert.assertEquals(searchPage.getStatusOption(), "All");
        Assert.assertEquals(searchPage.getResultsCount(), 8);
    }

    @Test
    public void testingCategoryReturnsThreeResultsTest() {
        SearchPage searchPage = openSearchPage();

        searchPage.selectCategory("Testing");
        searchPage.clickSearchButton();

        Assert.assertEquals(searchPage.getResultsCount(), 3);
        Assert.assertEquals(searchPage.getSearchResults().size(), 3);
    }

    @Test
    public void testingCategoryAndActiveStatusReturnsThreeResultsTest() {
        SearchPage searchPage = openSearchPage();

        searchPage.selectCategory("Testing");
        searchPage.selectStatus("Active");
        searchPage.clickSearchButton();

        Assert.assertEquals(searchPage.getResultsCount(), 3);
        Assert.assertEquals(searchPage.getSearchResults().size(), 3);
    }

    @Test
    public void searchTermCategoryAndStatusFiltersCanBeCombinedTest() {
        SearchPage searchPage = openSearchPage();

        searchPage.searchForText("testing");
        searchPage.selectCategory("Testing");
        searchPage.selectStatus("Active");
        searchPage.clickSearchButton();

        Assert.assertEquals(searchPage.getResultsCount(), 3);
        Assert.assertEquals(searchPage.getSearchResults().size(), 3);
        Assert.assertTrue(resultExists(searchPage, "Selenium WebDriver"));
        Assert.assertTrue(resultExists(searchPage, "TestNG"));
        Assert.assertTrue(resultExists(searchPage, "Page Object Model"));
    }

    @Test
    public void testingCategoryAndInactiveStatusReturnsNoResultsTest() {
        SearchPage searchPage = openSearchPage();

        searchPage.selectCategory("Testing");
        searchPage.selectStatus("Inactive");
        searchPage.clickSearchButton();

        Assert.assertEquals(searchPage.getResultsCount(), 0);
        Assert.assertTrue(searchPage.getSearchResults().isEmpty());
        Assert.assertEquals(searchPage.getNoResultsMessage(), "No results found");
    }

    @Test
    public void mismatchedSearchTermAndCategoryReturnsNoResultsTest() {
        SearchPage searchPage = openSearchPage();

        searchPage.searchForText("maven");
        searchPage.selectCategory("Testing");
        searchPage.clickSearchButton();

        Assert.assertEquals(searchPage.getResultsCount(), 0);
        Assert.assertTrue(searchPage.getSearchResults().isEmpty());
        Assert.assertEquals(searchPage.getNoResultsMessage(), "No results found");
    }

    @Test
    public void activeStatusReturnsSevenResultsTest() {
        SearchPage searchPage = openSearchPage();

        searchPage.selectStatus("Active");
        searchPage.clickSearchButton();

        Assert.assertEquals(searchPage.getResultsCount(), 7);
        Assert.assertEquals(searchPage.getSearchResults().size(), 7);
    }

    @Test
    public void resultRowContainsIdNameCategoryAndStatusTest() {
        SearchPage searchPage = openSearchPage();

        searchPage.searchForText("maven");
        searchPage.clickSearchButton();

        Assert.assertEquals(searchPage.getSearchResults().size(), 1);
        Assert.assertEquals(searchPage.getSearchResults().get(0), "5 Maven Build Tool Active");
    }

    @Test
    public void clearButtonResetsSearchFiltersAndResultsTest() {
        SearchPage searchPage = openSearchPage();

        searchPage.searchForText("Python");
        searchPage.selectCategory("Testing");
        searchPage.selectStatus("Inactive");
        searchPage.clickSearchButton();
        searchPage.clickClearButton();

        Assert.assertEquals(searchPage.getSearchTerm(), "");
        Assert.assertEquals(searchPage.getCategoryOption(), "All");
        Assert.assertEquals(searchPage.getStatusOption(), "All");
        Assert.assertEquals(searchPage.getResultsCount(), 8);
        Assert.assertEquals(searchPage.getSearchResults().size(), 8);
    }

    private SearchPage openSearchPage() {
        return loginPage.login("admin", "admin123").clickSearchPageButton();
    }

    private boolean resultExists(SearchPage searchPage, String expectedText) {
        return searchPage.getSearchResults()
                .stream()
                .anyMatch(result -> result.contains(expectedText));
    }
}
