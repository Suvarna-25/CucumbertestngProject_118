package com.rscodelabs.pageActions;

import com.rscodelabs.utils.WebElementActionHelper;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import com.rscodelabs.pages.ProductPage;


public class ProductPageActions extends WebElementActionHelper {
    WebDriver driver;
    ProductPage productPage;

    // Method to search for a product
    public void searchProduct(String productName) {
        enterInput(productPage.getSearchInput(), productName);
    }

    public boolean isSearchInputPresent(){
        return productPage.getSearchInput().isDisplayed();
    }

    // Method to filter by category
    public void filterByCategory(String category) {
        Select categorySelect = new Select(productPage.getCategoryDropdown());
        categorySelect.selectByValue(category);
    }

    // Method to sort products
    public void sortProducts(String sortOption) {
        Select sortSelect = new Select(productPage.getSortDropdown());
        sortSelect.selectByValue(sortOption);
    }

    // Method to search for a product and add it to cart
    public void searchAndAddProductToCart(String productName) {
        searchProduct(productName);
        clickWithWait(productPage.getAddToCartButtonByProductName(productName), 30);
    }

    // Method to search for two products and add them to cart one by one, then click cart button
    public void searchAndAddMultipleProductsToCart(String product1, String product2) {
        // Search for the first product
        searchProduct(product1);

        // Click Add to Cart for the first product
        clickWithWait(productPage.getAddToCartButtonByProductName(product1), 30);

        // Clear search and search for the second product
        clearAndSearch(product2);

        // Click Add to Cart for the second product
        clickWithWait(productPage.getAddToCartButtonByProductName(product2), 30);

        // Click the cart button to view the cart
        clickCartButton();
    }

    // Helper method to clear search input and enter new search term
    private void clearAndSearch(String productName) {
        WebElement searchElement = productPage.getSearchInput();
        searchElement.clear();
        enterInput(searchElement, productName);
    }

    // Method to click on the cart button
    public void clickCartButton() {
        System.out.println("for Click cart");
        //clickWithWait(productPage.getCartButton(), 30);
    }

    // Constructor
    public ProductPageActions(WebDriver driver) {
        super(driver);
        this.driver = driver;
        productPage = new ProductPage(driver);
    }
}
