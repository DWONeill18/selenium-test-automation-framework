package com.example.tests.table;

import com.example.base.BaseTest;
import org.openqa.selenium.NoSuchElementException;
import org.testng.Assert;
import org.testng.annotations.Test;

public class EditUserTest extends BaseTest {

    @Test
    public void userExistsTest() {
        var formPage = loginPage.login("admin", "admin123");
        var tablePage = formPage.clickTablePageButton();

        Assert.assertTrue(tablePage.userExists("1"),
                "User with ID 1 should exist");
        Assert.assertFalse(tablePage.userExists("6"),
                "User with ID 6 should not exist, it's on the next page");
    }

    @Test
    public void usernameIsCorrectTest() {
        var formPage = loginPage.login("admin", "admin123");
        var tablePage = formPage.clickTablePageButton();

        String username = tablePage.getUsernameById("1");

        Assert.assertEquals(username, "User 1");
    }

    @Test
    public void missingUserDoesNotExistTest() {
        var formPage = loginPage.login("admin", "admin123");
        var tablePage = formPage.clickTablePageButton();

        Assert.assertFalse(tablePage.userExists("999"),
                "User with ID 999 should not exist");
    }

    @Test
    public void editMissingUserThrowsExceptionTest() {
        var formPage = loginPage.login("admin", "admin123");
        var tablePage = formPage.clickTablePageButton();

        Assert.expectThrows(NoSuchElementException.class,
                () -> tablePage.editUser("999", "David", "Injured"));
    }

    @Test
    public void deleteMissingUserThrowsExceptionTest() {
        var formPage = loginPage.login("admin", "admin123");
        var tablePage = formPage.clickTablePageButton();

        Assert.expectThrows(NoSuchElementException.class,
                () -> tablePage.deleteUser("999"));
    }

    @Test
    public void editOneUserOnlyTest() {
        var formPage = loginPage.login("admin", "admin123");
        var tablePage = formPage.clickTablePageButton();

        String userTwoUsername = tablePage.getUsernameById("2");
        String userTwoStatus = tablePage.getStatusById("2");
        String userThreeUsername = tablePage.getUsernameById("3");
        String userThreeStatus = tablePage.getStatusById("3");
        String userFourUsername = tablePage.getUsernameById("4");
        String userFourStatus = tablePage.getStatusById("4");

        tablePage.editUser("1", "David", "Injured");

        Assert.assertEquals(tablePage.getUsernameById("1"), "David");
        Assert.assertEquals(tablePage.getStatusById("1"), "Injured");
        Assert.assertEquals(tablePage.getUsernameById("2"), userTwoUsername);
        Assert.assertEquals(tablePage.getStatusById("2"), userTwoStatus);
        Assert.assertEquals(tablePage.getUsernameById("3"), userThreeUsername);
        Assert.assertEquals(tablePage.getStatusById("3"), userThreeStatus);
        Assert.assertEquals(tablePage.getUsernameById("4"), userFourUsername);
        Assert.assertEquals(tablePage.getStatusById("4"), userFourStatus);
    }

    @Test
    public void editSecondUserTest() {
        var formPage = loginPage.login("admin", "admin123");
        var tablePage = formPage.clickTablePageButton();

        tablePage.editUser("2", "Alex", "Available");

        Assert.assertEquals(tablePage.getUsernameById("2"), "Alex");
        Assert.assertEquals(tablePage.getStatusById("2"), "Available");
    }

    @Test
    public void editUserOnSecondPageTest() {
        var formPage = loginPage.login("admin", "admin123");
        var tablePage = formPage.clickTablePageButton();

        tablePage.clickNextButton();
        tablePage.editUser("6", "Taylor", "Available");

        Assert.assertEquals(tablePage.getUsernameById("6"), "Taylor");
        Assert.assertEquals(tablePage.getStatusById("6"), "Available");
        Assert.assertFalse(tablePage.userExists("1"),
                "First page user should not appear while still on second page");
    }

    @Test
    public void editUsernameOnlyTest() {
        var formPage = loginPage.login("admin", "admin123");
        var tablePage = formPage.clickTablePageButton();

        String originalStatus = tablePage.getStatusById("1");

        tablePage.editUser("1", "David", originalStatus);

        Assert.assertEquals(tablePage.getUsernameById("1"), "David");
        Assert.assertEquals(tablePage.getStatusById("1"), originalStatus);
    }

    @Test
    public void editStatusOnlyTest() {
        var formPage = loginPage.login("admin", "admin123");
        var tablePage = formPage.clickTablePageButton();

        String originalUsername = tablePage.getUsernameById("1");

        tablePage.editUser("1", originalUsername, "Injured");

        Assert.assertEquals(tablePage.getUsernameById("1"), originalUsername);
        Assert.assertEquals(tablePage.getStatusById("1"), "Injured");
    }

    @Test
    public void cancelUsernameEditDoesNotChangeUserTest() {
        var formPage = loginPage.login("admin", "admin123");
        var tablePage = formPage.clickTablePageButton();

        String originalUsername = tablePage.getUsernameById("1");
        String originalStatus = tablePage.getStatusById("1");

        tablePage.cancelUsernameEdit("1");

        Assert.assertEquals(tablePage.getUsernameById("1"), originalUsername);
        Assert.assertEquals(tablePage.getStatusById("1"), originalStatus);
    }

    @Test
    public void cancelStatusEditDoesNotChangeUserTest() {
        var formPage = loginPage.login("admin", "admin123");
        var tablePage = formPage.clickTablePageButton();

        String originalUsername = tablePage.getUsernameById("1");
        String originalStatus = tablePage.getStatusById("1");

        tablePage.cancelStatusEdit("1", originalUsername);

        Assert.assertEquals(tablePage.getUsernameById("1"), originalUsername);
        Assert.assertEquals(tablePage.getStatusById("1"), originalStatus);
    }

    @Test
    public void emptyUsernameEditDoesNotChangeUserTest() {
        var formPage = loginPage.login("admin", "admin123");
        var tablePage = formPage.clickTablePageButton();

        String originalUsername = tablePage.getUsernameById("1");
        String originalStatus = tablePage.getStatusById("1");

        tablePage.editUser("1", "", originalStatus);

        Assert.assertEquals(tablePage.getUsernameById("1"), originalUsername);
        Assert.assertEquals(tablePage.getStatusById("1"), originalStatus);
    }

    @Test
    public void emptyStatusEditDoesNotChangeUserTest() {
        var formPage = loginPage.login("admin", "admin123");
        var tablePage = formPage.clickTablePageButton();

        String originalUsername = tablePage.getUsernameById("1");
        String originalStatus = tablePage.getStatusById("1");

        tablePage.editUser("1", originalUsername, "");

        Assert.assertEquals(tablePage.getUsernameById("1"), originalUsername);
        Assert.assertEquals(tablePage.getStatusById("1"), originalStatus);
    }

    @Test
    public void whitespaceUsernameEditClearsUsernameTest() {
        var formPage = loginPage.login("admin", "admin123");
        var tablePage = formPage.clickTablePageButton();

        String originalStatus = tablePage.getStatusById("1");

        tablePage.editUser("1", "   ", originalStatus);

        Assert.assertEquals(tablePage.getUsernameById("1"), "");
        Assert.assertEquals(tablePage.getStatusById("1"), originalStatus);
    }

    @Test
    public void whitespaceStatusEditClearsStatusTest() {
        var formPage = loginPage.login("admin", "admin123");
        var tablePage = formPage.clickTablePageButton();

        String originalUsername = tablePage.getUsernameById("1");

        tablePage.editUser("1", originalUsername, "   ");

        Assert.assertEquals(tablePage.getUsernameById("1"), originalUsername);
        Assert.assertEquals(tablePage.getStatusById("1"), "");
    }

    @Test
    public void deleteOneUserOnlyTest() {
        var formPage = loginPage.login("admin", "admin123");
        var tablePage = formPage.clickTablePageButton();

        tablePage.deleteUser("1");

        Assert.assertFalse(tablePage.userExists("1"), "User with ID 1 should not exist");
        Assert.assertTrue(tablePage.userExists("2"), "User with ID 2 should exist");
        Assert.assertTrue(tablePage.userExists("3"), "User with ID 3 should exist");
        Assert.assertTrue(tablePage.userExists("4"), "User with ID 4 should exist");
    }

    @Test
    public void deleteUserOnSecondPageTest() {
        var formPage = loginPage.login("admin", "admin123");
        var tablePage = formPage.clickTablePageButton();

        tablePage.clickNextButton();
        tablePage.deleteUser("6");

        Assert.assertFalse(tablePage.userExists("6"), "User with ID 6 should not exist");
        Assert.assertTrue(tablePage.userExists("7"), "User with ID 7 should still exist");
        Assert.assertFalse(tablePage.userExists("1"),
                "First page user should not appear while still on second page");
    }

    @Test
    public void adminCanEditCancelDeleteAndPaginateTableWorkflowTest() {
        var formPage = loginPage.login("admin", "admin123");
        var tablePage = formPage.clickTablePageButton();
        tablePage.clickNextButton();

        Assert.assertTrue(tablePage.userExists("6"), "Expected user 6 on the second page");

        tablePage.editUser("6", "Taylor", "Injured");
        Assert.assertEquals(tablePage.getUsernameById("6"), "Taylor");
        Assert.assertEquals(tablePage.getStatusById("6"), "Injured");

        tablePage.cancelStatusEdit("6", "Taylor");
        Assert.assertEquals(tablePage.getUsernameById("6"), "Taylor",
                "Cancelling the follow-up status prompt should keep the edited username");
        Assert.assertEquals(tablePage.getStatusById("6"), "Injured",
                "Cancelling the follow-up status prompt should preserve the prior status");

        tablePage.deleteUser("6");
        Assert.assertFalse(tablePage.userExists("6"), "Deleted user should be removed from the current page");
        Assert.assertTrue(tablePage.userExists("7"), "Other users on the page should remain");
        Assert.assertEquals(tablePage.getPageIndicatorText(), "2/3",
                "Pagination should remain on a valid page after deleting a row");

        tablePage.clickNextButton();
        Assert.assertEquals(tablePage.getPageIndicatorText(), "3/3");
        Assert.assertTrue(tablePage.userExists("12"), "The final page should still contain the last user");
        Assert.assertFalse(tablePage.userExists("7"), "The prior page's users should not appear on the last page");
    }

}
