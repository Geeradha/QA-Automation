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
 * Page Object Class for SauceDemo Inventory / Products Page.
 * Strictly contains locators and action methods. NO assertions allowed here.
 */
public class InventoryPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators using By
    private final By titleLabel = By.className("title");
    private final By inventoryItems = By.className("inventory_item");
    private final By itemNames = By.className("inventory_item_name");
    private final By shoppingCartLink = By.className("shopping_cart_link");
    private final By shoppingCartBadge = By.className("shopping_cart_badge");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getTitleText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(titleLabel)).getText();
    }

    public List<String> getItemNames() {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(itemNames));
        return driver.findElements(itemNames).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public InventoryPage addItemToCartByName(String itemName) {
        String formattedName = itemName.toLowerCase().replace(" ", "-");
        By addToCartButton = By.id("add-to-cart-" + formattedName);
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
        return this;
    }

    public InventoryPage removeItemFromCartByName(String itemName) {
        String formattedName = itemName.toLowerCase().replace(" ", "-");
        By removeButton = By.id("remove-" + formattedName);
        wait.until(ExpectedConditions.elementToBeClickable(removeButton)).click();
        return this;
    }

    public CartPage clickShoppingCart() {
        wait.until(ExpectedConditions.elementToBeClickable(shoppingCartLink)).click();
        return new CartPage(driver);
    }

    public int getCartBadgeCount() {
        List<WebElement> badges = driver.findElements(shoppingCartBadge);
        if (badges.isEmpty()) {
            return 0;
        }
        return Integer.parseInt(badges.get(0).getText().trim());
    }

    public boolean isShoppingCartBadgeDisplayed() {
        return !driver.findElements(shoppingCartBadge).isEmpty();
    }
}
