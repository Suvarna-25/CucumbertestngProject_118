package com.rscodelabs.stepdefinitions;

import com.rscodelabs.pageActions.HomePageActions;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;

public class HomeSteps {
    HomePageActions homePageActions;
    WebDriver driver;
    public HomeSteps()
    {
        this.driver= utils.Driverfactory.getDriver();
        this.homePageActions=new HomePageActions(driver);
    }
    @Then("user should be redirected to the homepage")
    public void userShouldBeRedirectedToTheHomepage() {
        // Write code here that turns the phrase above into concrete actions
        System.out.println("user should be redirected to the homepage");
    }
    @Then("user clicks on  EcommerceExperience header")
    public void user_clicks_on_ecommerce_experience_header() {
     homePageActions.clickEcommerceHeader();
    }
}
