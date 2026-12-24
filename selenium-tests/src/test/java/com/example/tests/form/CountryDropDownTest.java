package com.example.tests.form;

import com.example.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;

public class CountryDropDownTest extends BaseTest {

    @DataProvider(name = "countries")
    public Object[][] countries() {
        return new Object[][] {{"UK"}, {"USA"}, {"India"}};
    }

    @Test(dataProvider = "countries")
    public void selectEachSupportedCountryTest(String country) {
        var formPage = loginPage.login("admin", "admin123");
        switch (country) {
            case "UK" -> formPage.selectUKFromDropDown();
            case "USA" -> formPage.selectUSFromDropDown();
            case "India" -> formPage.selectIndiaFromDropDown();
            default -> throw new IllegalArgumentException("Unsupported country: " + country);
        }

        Assert.assertTrue(formPage.isCountrySelected(country));
    }
}
