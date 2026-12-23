package com.example.tests.form;

import com.example.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class PriorityRadioButtonsTest extends BaseTest {

    @DataProvider(name = "priorities")
    public Object[][] priorities() {
        return new Object[][] {{"low"}, {"medium"}, {"high"}};
    }

    @Test(dataProvider = "priorities")
    public void selectPriorityRadioButtonTest(String priority) {
        var formPage = loginPage.login("admin", "admin123");
        switch (priority) {
            case "low" -> formPage.clickLowPriorityRadioButton();
            case "medium" -> formPage.clickMediumPriorityRadioButton();
            case "high" -> formPage.clickHighPriorityRadioButton();
            default -> throw new IllegalArgumentException("Unsupported priority: " + priority);
        }

        Assert.assertEquals(formPage.isLowPriorityButtonSelected(), priority.equals("low"));
        Assert.assertEquals(formPage.isMediumPriorityRadioButtonSelected(), priority.equals("medium"));
        Assert.assertEquals(formPage.isHighPriorityRadioButtonSelected(), priority.equals("high"));
    }

    @Test
    public void switchFromHighBackToLowPriorityTest() {
        var formPage = loginPage.login("admin", "admin123");
        formPage.clickHighPriorityRadioButton();
        formPage.clickLowPriorityRadioButton();

        Assert.assertTrue(formPage.isLowPriorityButtonSelected(),
                "Low priority should be selected after switching back from high");
        Assert.assertFalse(formPage.isMediumPriorityRadioButtonSelected(),
                "Medium priority should not be selected");
        Assert.assertFalse(formPage.isHighPriorityRadioButtonSelected(),
                "High priority should no longer be selected");
    }
}
