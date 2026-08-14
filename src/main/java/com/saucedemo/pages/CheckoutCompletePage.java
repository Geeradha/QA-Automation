package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class for SauceDemo Checkout Complete Page.
 * Locators: complete header ("Thank you for your order!"), dispatch text, back to products button, pony express logo.
 * Rule: NO assertions allowed in this class.
 */
public class CheckoutCompletePage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators using By
    private final By pageTitle = By.className("title");
    private final By completeHeader = By.className("complete-header");
    private final By completeText = By.className("complete-text");
    private final By backHomeButton = By.id("back-to-products");
    private final By ponyExpressImage = By.className("pony_express");

    public CheckoutCompletePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getPageTitleText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle)).getText();
    }

    public String getHeaderText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(completeHeader)).getText();
    }

    public boolean isSuccessHeaderDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(completeHeader)).isDisplayed();
    }

    public String getDispatchText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(completeText)).getText();
    }

    public InventoryPage clickBackHome() {
        wait.until(ExpectedConditions.elementToBeClickable(backHomeButton)).click();
        return new InventoryPage(driver);
    }

    public boolean isPonyExpressImageDisplayed() {
        return !driver.findElements(ponyExpressImage).isEmpty() &&
               driver.findElement(ponyExpressImage).isDisplayed();
    }
}
