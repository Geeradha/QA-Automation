package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class for SauceDemo Checkout Step One: Your Information Page.
 * Locators: first name, last name, zip code fields, continue button, cancel button, error message.
 * Rule: NO assertions allowed in this class.
 */
public class CheckoutInfoPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators using By
    private final By pageTitle = By.className("title");
    private final By firstNameInput = By.id("first-name");
    private final By lastNameInput = By.id("last-name");
    private final By postalCodeInput = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By cancelButton = By.id("cancel");
    private final By errorMessageContainer = By.cssSelector("[data-test='error']");

    public CheckoutInfoPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getPageTitleText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle)).getText();
    }

    public CheckoutInfoPage enterFirstName(String firstName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput)).clear();
        driver.findElement(firstNameInput).sendKeys(firstName);
        return this;
    }

    public CheckoutInfoPage enterLastName(String lastName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameInput)).clear();
        driver.findElement(lastNameInput).sendKeys(lastName);
        return this;
    }

    public CheckoutInfoPage enterPostalCode(String postalCode) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(postalCodeInput)).clear();
        driver.findElement(postalCodeInput).sendKeys(postalCode);
        return this;
    }

    public CheckoutInfoPage fillCheckoutInfo(String firstName, String lastName, String zipCode) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(zipCode);
        return this;
    }

    public CheckoutOverviewPage clickContinue() {
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
        return new CheckoutOverviewPage(driver);
    }

    public CartPage clickCancel() {
        wait.until(ExpectedConditions.elementToBeClickable(cancelButton)).click();
        return new CartPage(driver);
    }

    public String getErrorMessageText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessageContainer)).getText();
    }

    public boolean isErrorMessageDisplayed() {
        return !driver.findElements(errorMessageContainer).isEmpty() &&
               driver.findElement(errorMessageContainer).isDisplayed();
    }
}
