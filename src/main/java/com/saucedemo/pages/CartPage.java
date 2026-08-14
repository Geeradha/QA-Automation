package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Page Object Class for SauceDemo Cart Page.
 * Locators: checkout button, continue shopping button, cart items, item details, remove buttons.
 * Rule: NO assertions allowed in this class.
 */
public class CartPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators using By
    private final By pageTitle = By.className("title");
    private final By checkoutButton = By.id("checkout");
    private final By continueShoppingButton = By.id("continue-shopping");
    private final By cartItems = By.className("cart_item");
    private final By itemNames = By.className("inventory_item_name");
    private final By itemPrices = By.className("inventory_item_price");
    private final By cartQuantities = By.className("cart_quantity");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getPageTitleText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle)).getText();
    }

    public CheckoutInfoPage clickCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton)).click();
        return new CheckoutInfoPage(driver);
    }

    public InventoryPage clickContinueShopping() {
        wait.until(ExpectedConditions.elementToBeClickable(continueShoppingButton)).click();
        return new InventoryPage(driver);
    }

    public int getCartItemCount() {
        return driver.findElements(cartItems).size();
    }

    public List<String> getItemNames() {
        return driver.findElements(itemNames).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public List<Double> getItemPrices() {
        return driver.findElements(itemPrices).stream()
                .map(el -> Double.parseDouble(el.getText().replace("$", "").trim()))
                .collect(Collectors.toList());
    }

    public boolean isItemInCart(String itemName) {
        return getItemNames().contains(itemName);
    }

    public CartPage removeItemByName(String itemName) {
        String formattedName = itemName.toLowerCase().replace(" ", "-");
        By removeButton = By.id("remove-" + formattedName);
        wait.until(ExpectedConditions.elementToBeClickable(removeButton)).click();
        return this;
    }

    public boolean isCheckoutButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(checkoutButton)).isDisplayed();
    }
}
