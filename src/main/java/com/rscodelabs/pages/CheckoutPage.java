package com.rscodelabs.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage {

    private WebDriver driver;

    // Shipping Information Fields
    @FindBy(name = "firstName")
    private WebElement firstNameInput;

    @FindBy(name = "lastName")
    private WebElement lastNameInput;

    @FindBy(name = "email")
    private WebElement emailInput;

    @FindBy(name = "phone")
    private WebElement phoneInput;

    @FindBy(name = "address")
    private WebElement addressInput;

    @FindBy(name = "city")
    private WebElement cityInput;

    @FindBy(name = "state")
    private WebElement stateInput;

    @FindBy(name = "zipCode")
    private WebElement zipCodeInput;

    // Continue to Payment button
    @FindBy(xpath = "//button[contains(., 'Continue to Payment')]")
    private WebElement continueToPaymentButton;

    // Payment Information Fields (assuming common payment form structure)
    @FindBy(name = "cardholderName")
    private WebElement cardholderNameInput;

    @FindBy(name = "cardNumber")
    private WebElement cardNumberInput;

    @FindBy(name = "expiryDate")
    private WebElement expiryDateInput;

    @FindBy(name = "cvv")
    private WebElement cvvInput;

    // Review Order button
    @FindBy(xpath = "//button[contains(., 'Review Order')]")
    private WebElement reviewOrderButton;

    // Place Order button
    @FindBy(xpath = "//button[contains(., 'Place Order')]")
    private WebElement placeOrderButton;

    // Getters for Shipping Information
    public WebElement getFirstNameInput() {
        return firstNameInput;
    }

    public WebElement getLastNameInput() {
        return lastNameInput;
    }

    public WebElement getEmailInput() {
        return emailInput;
    }

    public WebElement getPhoneInput() {
        return phoneInput;
    }

    public WebElement getAddressInput() {
        return addressInput;
    }

    public WebElement getCityInput() {
        return cityInput;
    }

    public WebElement getStateInput() {
        return stateInput;
    }

    public WebElement getZipCodeInput() {
        return zipCodeInput;
    }

    public WebElement getContinueToPaymentButton() {
        return continueToPaymentButton;
    }

    // Getters for Payment Information
    public WebElement getCardholderNameInput() {
        return cardholderNameInput;
    }

    public WebElement getCardNumberInput() {
        return cardNumberInput;
    }

    public WebElement getExpiryDateInput() {
        return expiryDateInput;
    }

    public WebElement getCvvInput() {
        return cvvInput;
    }

    public WebElement getReviewOrderButton() {
        return reviewOrderButton;
    }

    public WebElement getPlaceOrderButton() {
        return placeOrderButton;
    }

    // Constructor
    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
}
