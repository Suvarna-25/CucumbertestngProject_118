package com.rscodelabs.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {

    private WebDriver driver;

    // Proceed to Checkout button
    @FindBy(xpath = "//button[contains(., 'Proceed to Checkout')]")
    private WebElement proceedToCheckoutButton;

    // Getter
    public WebElement getProceedToCheckoutButton() {
        return proceedToCheckoutButton;
    }

    // Constructor
    public CartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
}