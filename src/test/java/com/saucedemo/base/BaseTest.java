package com.saucedemo.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

/**
 * Base Test class responsible for WebDriver initialization, configuration, and teardown.
 * All TestNG test classes inherit from this base class to ensure consistent setup/teardown execution.
 */
public class BaseTest {
    // Protected driver instance accessible by child test classes
    protected WebDriver driver;
    
    // Application base URL constant
    protected static final String BASE_URL = "https://www.saucedemo.com/";

    /**
     * Setup method executed before every @Test method.
     * Initializes ChromeDriver, sets browser options, configures window maximization and implicit wait,
     * and navigates to the target application URL.
     */
    @BeforeMethod
    public void setUp() {
        // Step 1: Automatically download and setup the matching ChromeDriver binary
        WebDriverManager.chromedriver().setup();

        // Step 2: Configure Chrome Options for clean and stable execution
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new"); // Runs Chrome in headless mode for CI/CD compatibility
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");

        // Step 3: Initialize the ChromeDriver instance with configured options
        driver = new ChromeDriver(options);

        // Step 4: Maximize the browser window
        driver.manage().window().maximize();

        // Step 5: Configure global implicit wait timeout (10 seconds)
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Step 6: Configure page load timeout (20 seconds)
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));

        // Step 7: Navigate to the Swag Labs (SauceDemo) website
        driver.get(BASE_URL);
    }

    /**
     * Teardown method executed after every @Test method.
     * Ensures driver session is safely closed to prevent memory leaks and orphaned browser processes.
     */
    @AfterMethod
    public void tearDown() {
        // Step 8: Quit driver and close all associated browser windows
        if (driver != null) {
            driver.quit();
        }
    }
}
