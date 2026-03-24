package com.rscodelabs.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {

    // Search input field
    @FindBy(css = "input[placeholder='Search products...']")
    private WebElement searchInput;

    // Category filter dropdown
    @FindBy(xpath = "//select[option[@value='Electronics' or @value='Food & Beverages' or @value='Furniture']]")
    private WebElement categoryDropdown;

    // Sort dropdown
    @FindBy(xpath = "//select[option[@value='name' or @value='price-low' or @value='price-high' or @value='rating']]")
    private WebElement sortDropdown;

    // Cart button (header cart icon)
    @FindBy(xpath = "//button[.//svg[contains(@class,'lucide-shopping-cart')]]")
    private WebElement cartButton;

    // Getters
    public WebElement getSearchInput() {
        return searchInput;
    }

    public WebElement getCategoryDropdown() {
        return categoryDropdown;
    }

    public WebElement getSortDropdown() {
        return sortDropdown;
    }

    public WebElement getCartButton() {
        return cartButton;
    }

    // Dynamic locator for product by name
    public WebElement getProductByName(String productName) {
        return driver.findElement(By.xpath("//h3[text()='" + productName + "']"));
    }

    // Dynamic locator for "Add to Cart" button for a specific product by product name
    public WebElement getAddToCartButtonByProductName(String productName) {
        // XPath to find the Add to Cart button within the product card containing the specified product name
        return driver.findElement(By.xpath(
                "//h3[text()='" + productName + "']/ancestor::div[contains(@class, 'bg-white rounded-xl shadow-lg')]//button[contains(., 'Add to Cart')]"
        ));
    }

    // Constructor
    public ProductPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    private WebDriver driver;
}