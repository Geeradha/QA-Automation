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
 * Page Object Class for SauceDemo Checkout Step Two: Overview Page.
 * Locators: finish button, cancel button, item elements, subtotal/tax/total labels, item total calculation.
 * Rule: NO assertions allowed in this class.
 */
public class CheckoutOverviewPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators using By
    private final By pageTitle = By.className("title");
    private final By finishButton = By.id("finish");
    private final By cancelButton = By.id("cancel");
    private final By cartItems = By.className("cart_item");
    private final By itemNames = By.className("inventory_item_name");
    private final By itemPrices = By.className("inventory_item_price");
    private final By subtotalLabel = By.className("summary_subtotal_label");
    private final By taxLabel = By.className("summary_tax_label");
    private final By totalLabel = By.className("summary_total_label");
    private final By paymentInfoLabel = By.cssSelector("[data-test='payment-info-value']");
    private final By shippingInfoLabel = By.cssSelector("[data-test='shipping-info-value']");

    public CheckoutOverviewPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getPageTitleText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle)).getText();
    }

    public CheckoutCompletePage clickFinish() {
        wait.until(ExpectedConditions.elementToBeClickable(finishButton)).click();
        return new CheckoutCompletePage(driver);
    }

    public InventoryPage clickCancel() {
        wait.until(ExpectedConditions.elementToBeClickable(cancelButton)).click();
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
                .map(el -> parseCurrencyValue(el.getText()))
                .collect(Collectors.toList());
    }

    /**
     * Calculates the sum of all individual item prices listed on the overview page.
     * @return sum of item prices as double
     */
    public double calculateItemsSubtotal() {
        return getItemPrices().stream().mapToDouble(Double::doubleValue).sum();
    }

    public String getSubtotalText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(subtotalLabel)).getText();
    }

    public double getSubtotal() {
        return parseCurrencyValue(getSubtotalText());
    }

    public String getTaxText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(taxLabel)).getText();
    }

    public double getTax() {
        return parseCurrencyValue(getTaxText());
    }

    public String getTotalText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(totalLabel)).getText();
    }

    public double getTotal() {
        return parseCurrencyValue(getTotalText());
    }

    public String getPaymentInfo() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(paymentInfoLabel)).getText();
    }

    public String getShippingInfo() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(shippingInfoLabel)).getText();
    }

    /**
     * Helper method to parse numeric dollar values from strings like "Item total: $29.99" or "$15.99"
     */
    private double parseCurrencyValue(String text) {
        String cleaned = text.replaceAll("[^0-9.]", "");
        if (cleaned.isEmpty()) {
            return 0.0;
        }
        return Double.parseDouble(cleaned);
    }
}
