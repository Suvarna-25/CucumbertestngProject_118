package com.rscodelabs.pages;  // Adjust package to match your project (e.g., com.rscodelabs.pages)

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    // Email input field (located by type and placeholder for uniqueness)
    @FindBy(css = "input[type='email'][placeholder='Enter your email']")
    private WebElement emailInput;

    // Password input field (located by type and placeholder)
    @FindBy(css = "input[type='password'][placeholder='Enter your password']")
    private WebElement passwordInput;

    // Forgot Password button (located by XPath for exact text match, as it's a button)
    @FindBy(xpath = "//button[text()='Forgot Password?']")
    private WebElement forgotPasswordButton;

    // Sign In button (located by type, as it's the submit button)
    @FindBy(css = "button[type='submit']")
    private WebElement signInButton;

    // Getter for email input
    public WebElement getEmailInput() {
        return emailInput;
    }

    // Getter for password input
    public WebElement getPasswordInput() {
        return passwordInput;
    }

    // Getter for forgot password button
    public WebElement getForgotPasswordButton() {
        return forgotPasswordButton;
    }

    // Getter for sign in button
    public WebElement getSignInButton() {
        return signInButton;
    }

    // Constructor to initialize elements
    public LoginPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}