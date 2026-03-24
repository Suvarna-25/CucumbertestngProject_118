package com.rscodelabs.stepdefinitions;

import com.rscodelabs.pageActions.LoginPageActions;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

import java.sql.SQLOutput;

public class loginSteps {

    LoginPageActions loginPageActions;
    WebDriver driver;
    public loginSteps()
    {
        this.driver= utils.Driverfactory.getDriver();
        loginPageActions=new LoginPageActions(driver);
    }
    @Given("user is on the login page")
    public void userIsOnTheLoginPage()
    {
        driver.get("https://rscodelabs.in/");
        loginPageActions.login("rscodelabs123@gmail.com","demo123");
        System.out.println("user is on the login page");
    }

    @When("enter valid credentials")
    public void enterValidCredentials() {
        // Write code here that turns the phrase above into concrete actions
        System.out.println("Enter valid credentials");
    }
   @When("user provides username {string} and password {string}")
    public void user_provides_username_user1_and_password_pass1(String username,String password) {
    System.out.println("username: " + username);
    System.out.println("username: " + password);
}










}
