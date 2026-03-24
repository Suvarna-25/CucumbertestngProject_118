package com.rscodelabs.stepdefinitions;

import com.rscodelabs.pageActions.ProductPageActions;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;

public class ProductSteps {
    WebDriver driver;
    ProductPageActions productPageActions;
    public ProductSteps()
    {
        this.driver= utils.Driverfactory.getDriver();
        this.productPageActions=new ProductPageActions(driver);
    }
    @Then("user searches and adds {string} and {string} to the cart")
    public void user_searches_and_adds_and_to_the_cart(String string, String string2) {
        productPageActions.searchAndAddMultipleProductsToCart("Portable bluetooth speaker","wireless bluetooth headphones");
        productPageActions.clickCartButton();
    }

}
