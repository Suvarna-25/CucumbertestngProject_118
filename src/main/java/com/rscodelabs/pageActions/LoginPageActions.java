package com.rscodelabs.pageActions;  // Adjusted to match your project structure

import com.rscodelabs.utils.WebElementActionHelper;
import org.openqa.selenium.WebDriver;
import com.rscodelabs.pages.LoginPage;  // Assuming LoginPage is in com.rscodelabs.pages

public class LoginPageActions extends WebElementActionHelper {
    WebDriver driver;
    LoginPage loginPage;

    // Method to perform login by entering username, password, and clicking submit
    public void login(String username, String password) {
        // Enter username
        enterInput(loginPage.getEmailInput(), username);

        // Enter password
        enterInput(loginPage.getPasswordInput(), password);

        // Click submit button with wait
        clickWithWait(loginPage.getSignInButton(), 30);
    }

    // Constructor
    public LoginPageActions(WebDriver driver) {
        super(driver);
        this.driver = driver;
        loginPage = new LoginPage(driver);
    }
}