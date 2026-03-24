package com.rscodelabs.pageActions;

import com.rscodelabs.utils.WebElementActionHelper;
import org.openqa.selenium.WebDriver;
import com.rscodelabs.pages.CheckoutPage;
import com.rscodelabs.utils.JsonUtil;

import java.util.Map;

public class CheckoutPageActions extends WebElementActionHelper {
    WebDriver driver;
    CheckoutPage checkoutPage;

    // Method to fill shipping information from JSON and click Continue to Payment
    public void fillShippingInformation(String jsonFilePath) {
        Map<String, Object> shippingData = JsonUtil.readJsonFile(jsonFilePath);

        if (shippingData != null) {
            // Fill shipping form fields
            if (shippingData.containsKey("firstName")) {
                enterInput(checkoutPage.getFirstNameInput(), shippingData.get("firstName").toString());
            }

            if (shippingData.containsKey("lastName")) {
                enterInput(checkoutPage.getLastNameInput(), shippingData.get("lastName").toString());
            }

            if (shippingData.containsKey("email")) {
                enterInput(checkoutPage.getEmailInput(), shippingData.get("email").toString());
            }

            if (shippingData.containsKey("phone")) {
                enterInput(checkoutPage.getPhoneInput(), shippingData.get("phone").toString());
            }

            if (shippingData.containsKey("address")) {
                enterInput(checkoutPage.getAddressInput(), shippingData.get("address").toString());
            }

            if (shippingData.containsKey("city")) {
                enterInput(checkoutPage.getCityInput(), shippingData.get("city").toString());
            }

            if (shippingData.containsKey("state")) {
                enterInput(checkoutPage.getStateInput(), shippingData.get("state").toString());
            }

            if (shippingData.containsKey("zipCode")) {
                enterInput(checkoutPage.getZipCodeInput(), shippingData.get("zipCode").toString());
            }
        }

        // Click Continue to Payment button
        clickWithWait(checkoutPage.getContinueToPaymentButton(), 30);
    }

    // Method to fill payment information from JSON and click Review Order
    public void fillPaymentInformation(String jsonFilePath) {
        Map<String, Object> paymentData = JsonUtil.readJsonFile(jsonFilePath);

        if (paymentData != null) {
            // Fill payment form fields
            if (paymentData.containsKey("cardholderName")) {
                enterInput(checkoutPage.getCardholderNameInput(), paymentData.get("cardholderName").toString());
            }

            if (paymentData.containsKey("cardNumber")) {
                enterInput(checkoutPage.getCardNumberInput(), paymentData.get("cardNumber").toString());
            }

            if (paymentData.containsKey("expiryDate")) {
                enterInput(checkoutPage.getExpiryDateInput(), paymentData.get("expiryDate").toString());
            }

            if (paymentData.containsKey("cvv")) {
                enterInput(checkoutPage.getCvvInput(), paymentData.get("cvv").toString());
            }
        }

        // Click Review Order button
        clickWithWait(checkoutPage.getReviewOrderButton(), 50);
    }

    // Method to place order
    public void placeOrder() {
        clickWithWait(checkoutPage.getPlaceOrderButton(), 30);
    }

    // Combined method: Fill shipping and payment info, and place order
    public void completeCheckout(String shippingJsonPath, String paymentJsonPath) {
        fillShippingInformation(shippingJsonPath);
        fillPaymentInformation(paymentJsonPath);
        placeOrder();
    }

    // Constructor
    public CheckoutPageActions(WebDriver driver) {
        super(driver);
        this.driver = driver;
        checkoutPage = new CheckoutPage(driver);
    }

    public boolean isFirstNameInputPresent(){
        return checkoutPage.getFirstNameInput().isDisplayed();
    }
}
