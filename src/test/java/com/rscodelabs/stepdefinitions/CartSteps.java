package com.rscodelabs.stepdefinitions;

import com.rscodelabs.pageActions.CartPageActions;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;

public class CartSteps {
    WebDriver driver;
    CartPageActions cartPageActions;
    public CartSteps()
    {
        this.driver= utils.Driverfactory.getDriver();
        this.cartPageActions=new CartPageActions(driver);
    }
    @Then("user clicks to the cart button")
    public void user_clicks_to_the_cart_button() {
        System.out.println("User navigated to cart page");
    }
    @And("user clicks proceed to checkout button")
    public void userClicksProceedToCheckoutButton() {
cartPageActions.proceedToCheckout();
    }

}
