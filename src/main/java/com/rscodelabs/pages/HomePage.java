package com.rscodelabs.pages;  // Adjusted to match your project structure

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

    // "Start Practicing" element (located by XPath for exact text match, analogous to partialLinkText in the example)
    @FindBy(xpath = "//h3[text()='Ecommerce Experience']")
    private WebElement ecommerceExperienceHeader;


    // Search input field (located by CSS selector using placeholder for uniqueness)
    @FindBy(css = "input[placeholder='Search products...']")
    private WebElement searchInput;

    public WebElement getEcommerceExperienceHeader() {
        return ecommerceExperienceHeader;
    }

    // Getter for the "Start Practicing" element

    // Getter for the search input field
    public WebElement getSearchInput() {
        return searchInput;

    }
        // Constructor to initialize elements
    public HomePage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}