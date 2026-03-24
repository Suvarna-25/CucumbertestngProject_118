package com.rscodelabs;

import com.rscodelabs.pageActions.*;
import com.rscodelabs.utils.JsonUtil;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class TestClass {
    private WebDriver driver;
    private LoginPageActions loginActions;
    private HomePageActions homeActions;
    private ProductPageActions productActions;
    private CartPageActions cartActions;
    private CheckoutPageActions checkoutActions;

    @BeforeMethod
    public void setUp() {
        // Setup ChromeDriver
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        //options.addArguments("--headless"); // Run in headless mode for CI/CD
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        // Initialize Page Actions
        loginActions = new LoginPageActions(driver);
        homeActions = new HomePageActions(driver);
        productActions = new ProductPageActions(driver);
        cartActions = new CartPageActions(driver);
        checkoutActions = new CheckoutPageActions(driver);
    }

    @Test
    public void validateOrderPlacement() {
        // Step 1: Login to the Website
        driver.get("https://rscodelabs.in/");
        loginActions.login("rscodelabs123@gmail.com", "demo123");
        // Verify login success (assuming homepage has a specific element, e.g., search input)
        // Step 2: Click on Ecommerce Experience
        homeActions.clickEcommerceHeader();
        // Verify ecommerce page loaded (assuming URL change or specific element)
        Assert.assertTrue(productActions.isSearchInputPresent(),
                "Ecommerce page not loaded");

        // Step 3: Search for Two Products, Add Them to Cart, and Click on Cart Button
        productActions.searchAndAddMultipleProductsToCart("Portable Bluetooth Speaker", "Wireless Bluetooth Headphones");

        // Step 4: Click on Proceed to Checkout
        cartActions.proceedToCheckout();
        // Verify checkout page loaded
        Assert.assertTrue(checkoutActions.isFirstNameInputPresent(),
                "Checkout page not loaded");

        // Step 5: Enter Shipping and Payment Information, and Click on Place Order
        checkoutActions.fillShippingInformation("src/test/resources/testdata/shippingData.json");
        checkoutActions.fillPaymentInformation("src/test/resources/testdata/paymentData.json");
        checkoutActions.placeOrder();

        // Step 6: Validate Order Complete Message and Print Order Number
        // Assuming order confirmation page has an element with "Order Complete" text
        String pageSource = driver.getPageSource();
        Assert.assertTrue(pageSource.contains("Order Complete"), "Order Complete message not found");

        // Assuming order number is in an element with text like "Order #12345"
        // Adjust locator based on actual HTML (e.g., by XPath or CSS)
        String orderNumber = driver.findElement(org.openqa.selenium.By.xpath("//*[contains(text(), 'Order #')]")).getText();
        System.out.println("Order Number: " + orderNumber);
        Assert.assertNotNull(orderNumber, "Order number not found");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}