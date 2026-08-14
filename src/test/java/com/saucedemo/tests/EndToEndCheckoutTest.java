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
 * Test class executing end-to-end checkout flow.
 * Rule: ALL assertions reside strictly within TestNG test classes.
 */
public class EndToEndCheckoutTest extends BaseTest {

    @Test(description = "Verify successful end-to-end checkout flow with item price validation")
    public void testSuccessfulCheckoutFlow() {
        LoginPage loginPage = new LoginPage(driver);

        // 1. Login
        InventoryPage inventoryPage = loginPage.login("standard_user", "secret_sauce");
        Assert.assertEquals(inventoryPage.getTitleText(), "Products", "Title mismatch on Inventory Page");

        // 2. Add products to cart
        inventoryPage.addItemToCartByName("Sauce Labs Backpack")
                     .addItemToCartByName("Sauce Labs Bike Light");
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), 2, "Cart badge count mismatch");

        // 3. Navigate to Cart
        CartPage cartPage = inventoryPage.clickShoppingCart();
        Assert.assertEquals(cartPage.getPageTitleText(), "Your Cart", "Cart page title mismatch");
        Assert.assertEquals(cartPage.getCartItemCount(), 2, "Item count in cart mismatch");
        Assert.assertTrue(cartPage.isItemInCart("Sauce Labs Backpack"), "Backpack not found in cart");
        Assert.assertTrue(cartPage.isItemInCart("Sauce Labs Bike Light"), "Bike Light not found in cart");

        // 4. Proceed to Checkout Info
        CheckoutInfoPage checkoutInfoPage = cartPage.clickCheckout();
        Assert.assertEquals(checkoutInfoPage.getPageTitleText(), "Checkout: Your Information", "Checkout Info title mismatch");

        // 5. Fill Information & Continue
        CheckoutOverviewPage overviewPage = checkoutInfoPage
                .fillCheckoutInfo("John", "Doe", "90210")
                .clickContinue();

        Assert.assertEquals(overviewPage.getPageTitleText(), "Checkout: Overview", "Overview title mismatch");
        Assert.assertEquals(overviewPage.getCartItemCount(), 2, "Overview cart item count mismatch");

        // 6. Assert Item Total Calculation
        double calculatedSubtotal = overviewPage.calculateItemsSubtotal();
        double displayedSubtotal = overviewPage.getSubtotal();
        Assert.assertEquals(calculatedSubtotal, displayedSubtotal, 0.001, "Calculated subtotal does not match displayed subtotal");

        double tax = overviewPage.getTax();
        double total = overviewPage.getTotal();
        Assert.assertEquals(displayedSubtotal + tax, total, 0.001, "Subtotal + Tax does not match Total");

        // 7. Finish Order
        CheckoutCompletePage completePage = overviewPage.clickFinish();
        Assert.assertEquals(completePage.getPageTitleText(), "Checkout: Complete!", "Complete page title mismatch");
        Assert.assertTrue(completePage.isSuccessHeaderDisplayed(), "Success header is not displayed");
        Assert.assertEquals(completePage.getHeaderText(), "Thank you for your order!", "Success header message mismatch");
    }

    @Test(description = "Verify checkout information form validation error handling")
    public void testCheckoutInfoValidation() {
        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.login("standard_user", "secret_sauce");

        inventoryPage.addItemToCartByName("Sauce Labs Backpack");
        CartPage cartPage = inventoryPage.clickShoppingCart();
        CheckoutInfoPage checkoutInfoPage = cartPage.clickCheckout();

        // Click continue without filling mandatory fields
        checkoutInfoPage.clickContinue();

        Assert.assertTrue(checkoutInfoPage.isErrorMessageDisplayed(), "Error message should be displayed for empty form");
        Assert.assertTrue(checkoutInfoPage.getErrorMessageText().contains("First Name is required"),
                "Expected error message regarding missing first name");
    }
}
