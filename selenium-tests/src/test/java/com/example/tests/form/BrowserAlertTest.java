package com.example.tests.form;

import com.example.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;


public class BrowserAlertTest extends BaseTest {

    @Test
    public void browserAlertTest(){
        var formsPage = loginPage.login("admin", "admin123");
        if (!formsPage.isBrowserAlertCheckBoxSelected()) {
            formsPage.clickBrowserAlertCheckBox();
        }
        formsPage.clickSubmitButton();
        String expectedAlertText = "Form submitted successfully";
        Assert.assertEquals(formsPage.getBrowserAlertText(), expectedAlertText,
                "\n Actual and Expected Messages Do Not Match \n");
        formsPage.acceptBrowserAlert();
    }
}
