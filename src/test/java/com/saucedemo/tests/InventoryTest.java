package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test class covering Inventory and Cart badge management scenarios.
 * Rule: ALL assertions reside strictly within TestNG test classes.
 */
public class InventoryTest extends BaseTest {

    @Test(description = "Scenario 3: Add a single product to the cart from the Inventory page (verify badge updates to '1')")
    public void testAddSingleProductToCartBadgeUpdate() {
        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.login("standard_user", "secret_sauce");

        // Add single item to cart
        inventoryPage.addItemToCartByName("Sauce Labs Backpack");

        // Assertions
        Assert.assertTrue(inventoryPage.isShoppingCartBadgeDisplayed(), "Shopping cart badge should be displayed");
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), 1, "Cart badge count should equal 1");
    }
}
