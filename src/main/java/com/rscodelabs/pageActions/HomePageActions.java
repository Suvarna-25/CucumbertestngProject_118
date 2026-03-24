package com.rscodelabs.pageActions;

import com.rscodelabs.utils.WebElementActionHelper;
import org.openqa.selenium.WebDriver;
import com.rscodelabs.pages.HomePage;

public class HomePageActions extends WebElementActionHelper {
    WebDriver driver;
    HomePage homePage;

    // Method to click on "Start Practicing" link
    public void clickEcommerceHeader() {
        clickWithWait(homePage.getEcommerceExperienceHeader(), 30);
    }

    // Method to search for products on home page
    public void searchProducts(String searchTerm) {
        enterInput(homePage.getSearchInput(), searchTerm);
    }

    // Constructor
    public HomePageActions(WebDriver driver) {
        super(driver);
        this.driver = driver;
        homePage = new HomePage(driver);
    }
}