package tests;

import base.BaseTest;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

@Epic("Login Functionality")
@Feature("Invalid Login")
public class InvalidLoginTest extends BaseTest {

    @Test(description = "Verify error message with invalid username")
    @Severity(SeverityLevel.NORMAL)
    @Description("Test Case: Enter invalid username and verify the error message display")
    public void testInvalidUsername() {
        LoginPage loginPage = new LoginPage(driver);
        
        loginPage.enterUsername("invalid_user@test.com");
        loginPage.enterPassword("AnyPassword");
        loginPage.clickLogin();

        String error = loginPage.getErrorMessage();
        Assert.assertNotNull(error, "Error message should be displayed for invalid credentials");
        Assert.assertTrue(error.contains("Please check your username and password"), "Error message text is incorrect");
    }

    @Test(description = "Verify error message with empty password")
    @Severity(SeverityLevel.MINOR)
    @Description("Test Case: Enter valid username and empty password, then verify the error message")
    public void testEmptyPassword() {
        LoginPage loginPage = new LoginPage(driver);
        
        loginPage.enterUsername("testuser@salesforce.com");
        loginPage.enterPassword("");
        loginPage.clickLogin();

        String error = loginPage.getErrorMessage();
        Assert.assertNotNull(error, "Error message should be displayed for empty password");
    }
}
