package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.CheckoutCompletePage;
import com.saucedemo.pages.CheckoutInfoPage;
import com.saucedemo.pages.CheckoutOverviewPage;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test class covering Checkout Information and End-to-End Order Completion scenarios.
 * Rule: ALL assertions reside strictly within TestNG test classes.
 */
public class CheckoutTest extends BaseTest {

    @Test(priority = 1, description = "Scenario 4: Complete checkout information with valid data")
    public void testCompleteCheckoutInformationValidData() {
        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.login("standard_user", "secret_sauce");

        // Add product and proceed to checkout
        inventoryPage.addItemToCartByName("Sauce Labs Backpack");
        CartPage cartPage = inventoryPage.clickShoppingCart();
        CheckoutInfoPage checkoutInfoPage = cartPage.clickCheckout();

        // Fill valid checkout info and continue
        CheckoutOverviewPage overviewPage = checkoutInfoPage
                .fillCheckoutInfo("John", "Doe", "90210")
                .clickContinue();

        // Assertions
        Assert.assertEquals(overviewPage.getPageTitleText(), "Checkout: Overview", "Title mismatch on Checkout Overview page");
        Assert.assertTrue(driver.getCurrentUrl().contains("/checkout-step-two.html"), "URL does not contain /checkout-step-two.html");
    }

    @Test(priority = 2, description = "Scenario 5: Complete the end-to-end order process (Finish Checkout and verify success message)")
    public void testCompleteEndToEndOrderProcess() {
        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.login("standard_user", "secret_sauce");

        // Add product, navigate to cart, fill checkout info, and view overview
        inventoryPage.addItemToCartByName("Sauce Labs Backpack");
        CartPage cartPage = inventoryPage.clickShoppingCart();
        CheckoutInfoPage checkoutInfoPage = cartPage.clickCheckout();
        CheckoutOverviewPage overviewPage = checkoutInfoPage
                .fillCheckoutInfo("Jane", "Smith", "10001")
                .clickContinue();

        // Complete order by clicking Finish
        CheckoutCompletePage completePage = overviewPage.clickFinish();

        // Assertions
        Assert.assertEquals(completePage.getPageTitleText(), "Checkout: Complete!", "Title mismatch on Checkout Complete page");
        Assert.assertTrue(completePage.isSuccessHeaderDisplayed(), "Success header element should be displayed");
        Assert.assertEquals(completePage.getHeaderText(), "Thank you for your order!", "Success message text mismatch");
        Assert.assertTrue(completePage.getDispatchText().contains("Your order has been dispatched"),
                "Dispatch confirmation message mismatch");
    }
}
