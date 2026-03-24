package com.rscodelabs.pageActions;

import com.rscodelabs.utils.WebElementActionHelper;
import org.openqa.selenium.WebDriver;
import com.rscodelabs.pages.CartPage;


public class CartPageActions extends WebElementActionHelper {
    WebDriver driver;
    CartPage cartPage;

    // Method to proceed to checkout
    public void proceedToCheckout() {
        clickWithWait(cartPage.getProceedToCheckoutButton(), 30);
    }

    // Constructor
    public CartPageActions(WebDriver driver) {
        super(driver);
        this.driver = driver;
        cartPage = new CartPage(driver);
    }
}