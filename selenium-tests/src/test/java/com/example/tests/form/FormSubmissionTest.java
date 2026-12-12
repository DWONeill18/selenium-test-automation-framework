package com.example.tests.form;

import com.example.base.BaseTest;
import com.example.utils.DropDownUtility;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FormSubmissionTest extends BaseTest {

    @Test
    public void submitWithBrowserAlertDisabledDoesNotShowAlertTest() {
        var formPage = loginPage.login("admin", "admin123");
        formPage.unclickBrowserAlertCheckBox();

        formPage.clickSubmitButton();

        Assert.assertFalse(formPage.isBrowserAlertPresent(),
                "Browser alert should not appear when alert checkbox is disabled");
        Assert.assertEquals(formPage.getSubmissionText(), "Form submitted successfully");
    }

    @Test
    public void submissionMessageDisappearsAfterDelayTest() {
        var formPage = loginPage.login("admin", "admin123");
        formPage.unclickBrowserAlertCheckBox();

        formPage.clickSubmitButton();

        Assert.assertTrue(formPage.isSubmissionTextDisplayed(),
                "Submission message should be visible immediately after submitting");
        Assert.assertTrue(formPage.waitUntilSubmissionTextIsHidden(),
                "Submission message should disappear after the configured delay");
    }

    @Test
    public void completeFormSubmissionJourneyTest() {
        var formPage = loginPage.login("admin", "admin123");

        formPage.clickHighPriorityRadioButton();
        formPage.clickSportCheckBox();
        formPage.clickCodingCheckBox();
        formPage.clickMusicCheckBox();
        formPage.selectUSFromDropDown();
        formPage.unclickBrowserAlertCheckBox();

        Assert.assertTrue(formPage.isHighPriorityRadioButtonSelected());
        Assert.assertTrue(formPage.isSportSelected());
        Assert.assertTrue(formPage.isCodingSelected());
        Assert.assertTrue(formPage.isMusicSelected());
        Assert.assertTrue(DropDownUtility.isOptionSelected(driver, formPage.countryDropdown, "USA"));
        Assert.assertFalse(formPage.isBrowserAlertCheckBoxSelected());

        formPage.clickSubmitButton();

        Assert.assertFalse(formPage.isBrowserAlertPresent(),
                "Submission should not open a browser alert when alerts are disabled");
        Assert.assertEquals(formPage.getSubmissionText(), "Form submitted successfully");
        Assert.assertTrue(formPage.isHighPriorityRadioButtonSelected());
        Assert.assertTrue(formPage.isSportSelected());
        Assert.assertTrue(formPage.isCodingSelected());
        Assert.assertTrue(formPage.isMusicSelected());
        Assert.assertTrue(DropDownUtility.isOptionSelected(driver, formPage.countryDropdown, "USA"));
    }
}
