package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test class covering Login scenarios.
 * Rule: ALL assertions reside strictly within TestNG test classes.
 */
public class LoginTest extends BaseTest {

    @Test(priority = 1, description = "Scenario 1: Login with valid standard_user credentials")
    public void testValidStandardUserLogin() {
        LoginPage loginPage = new LoginPage(driver);

        // Perform login action
        InventoryPage inventoryPage = loginPage.login("standard_user", "secret_sauce");

        // Assertions
        Assert.assertEquals(inventoryPage.getTitleText(), "Products", "Header title mismatch on Products page");
        Assert.assertTrue(driver.getCurrentUrl().contains("/inventory.html"), "URL does not contain /inventory.html");
    }

    @Test(priority = 2, description = "Scenario 2: Login with locked_out_user credentials (verify error message)")
    public void testLockedOutUserLoginError() {
        LoginPage loginPage = new LoginPage(driver);

        // Perform login action with locked out user
        loginPage.login("locked_out_user", "secret_sauce");

        // Assertions
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message container should be visible");
        String actualErrorMessage = loginPage.getErrorMessage();
        String expectedErrorMessage = "Epic sadface: Sorry, this user has been locked out.";
        Assert.assertEquals(actualErrorMessage, expectedErrorMessage, "Locked out user error message text mismatch");
    }
}
