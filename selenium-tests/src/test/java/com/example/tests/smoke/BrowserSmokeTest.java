package com.example.tests.smoke;

import com.example.base.BaseTest;
import com.example.pages.FormPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/** A small critical-path check intended to run against each supported browser. */
public class BrowserSmokeTest extends BaseTest {

    @Test
    public void loginAndOpenMainSections() {
        FormPage formPage = loginPage.login("admin", "admin123");
        Assert.assertEquals(formPage.getFormHeaderText(), "Form");

        Assert.assertEquals(formPage.clickTablePageButton().getTableHeaderText(), "Table");
        Assert.assertEquals(formPage.clickSearchPageButton().getSearchPageHeader(), "Search");
    }
}
