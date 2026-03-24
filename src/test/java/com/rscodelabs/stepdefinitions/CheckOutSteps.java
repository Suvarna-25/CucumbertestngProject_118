package com.rscodelabs.stepdefinitions;

import com.rscodelabs.pageActions.CheckoutPageActions;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;

public class CheckOutSteps {
    WebDriver driver;
    CheckoutPageActions checkoutPageActions;
    public CheckOutSteps()
    {
        this.driver= utils.Driverfactory.getDriver();
        this.checkoutPageActions=new CheckoutPageActions(driver);
    }
    @Then("user fills the address details and place the order")
    public void user_fills_the_address_details_and_place_the_order() {
        checkoutPageActions.completeCheckout("john doe","123 main st");
        checkoutPageActions.fillPaymentInformation("src/test/resource/testdata/payment info.json");
        checkoutPageActions.fillShippingInformation("src/test/resource/testdata/shipping info.json");
        checkoutPageActions.placeOrder();
    }
}
