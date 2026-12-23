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

    @DataProvider(name = "priorityTransitions")
    public Object[][] priorityTransitions() {
        return new Object[][] {
                {"high", "medium"},
                {"high", "low"},
                {"medium", "high"},
                {"medium", "low"},
                {"low", "medium"},
                {"low", "high"}
        };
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

    @Test(dataProvider = "priorityTransitions")
    public void switchBetweenPriorityRadioButtonsTest(String startingPriority, String targetPriority) {
        var formPage = loginPage.login("admin", "admin123");
        selectPriority(formPage, startingPriority);
        selectPriority(formPage, targetPriority);

        Assert.assertEquals(formPage.isLowPriorityButtonSelected(), targetPriority.equals("low"));
        Assert.assertEquals(formPage.isMediumPriorityRadioButtonSelected(), targetPriority.equals("medium"));
        Assert.assertEquals(formPage.isHighPriorityRadioButtonSelected(), targetPriority.equals("high"));
    }

    private void selectPriority(com.example.pages.FormPage formPage, String priority) {
        switch (priority) {
            case "low" -> formPage.clickLowPriorityRadioButton();
            case "medium" -> formPage.clickMediumPriorityRadioButton();
            case "high" -> formPage.clickHighPriorityRadioButton();
            default -> throw new IllegalArgumentException("Unsupported priority: " + priority);
        }
    }
}
