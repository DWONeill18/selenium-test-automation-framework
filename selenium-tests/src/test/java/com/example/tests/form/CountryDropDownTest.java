package com.example.tests.form;

import com.example.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CountryDropDownTest extends BaseTest {

    @Test
    public void selectUKInCountryDropDownTest() {
        var formPage = loginPage.login("admin", "admin123");
        formPage.selectUKFromDropDown();

        Assert.assertTrue(formPage.isCountrySelected("UK"));
    }

    @Test
    public void selectUSInCountryDropDownTest() {
        var formPage = loginPage.login("admin", "admin123");
        formPage.selectUSFromDropDown();

        Assert.assertTrue(formPage.isCountrySelected("USA"));
    }

    @Test
    public void selectIndiaInCountryDropDownTest() {
        var formPage = loginPage.login("admin", "admin123");
        formPage.selectIndiaFromDropDown();

        Assert.assertTrue(formPage.isCountrySelected("India"));
    }
}
