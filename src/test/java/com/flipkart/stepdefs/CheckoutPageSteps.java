package com.flipkart.stepdefs;

import com.flipkart.pages.CartPage;
import com.flipkart.pages.CheckoutPage;
import io.cucumber.java.en.*;
import org.junit.Assert;

public class CheckoutPageSteps {

    private CartPage cartPage;
    private CheckoutPage checkoutPage;

    @Given("I have a product in my cart")
    public void iHaveAProductInMyCart() {
        // Assumes login step already ran; navigate to cart
        cartPage = new CartPage();
    }

    @When("I click Place Order")
    public void iClickPlaceOrder() {
        checkoutPage = cartPage.clickPlaceOrder();
    }

    @When("I proceed past the address step")
    public void iProceedPastTheAddressStep() {
        if (checkoutPage.hasSavedAddresses()) {
            checkoutPage.selectSavedAddressAtIndex(0);
        }
        checkoutPage.clickContinue();
    }

    @Then("the order summary should be displayed")
    public void theOrderSummaryShouldBeDisplayed() {
        Assert.assertTrue("Order summary should be visible", checkoutPage.isOrderSummaryDisplayed());
    }

    @Then("the address section should be displayed")
    public void theAddressSectionShouldBeDisplayed() {
        Assert.assertTrue("Address section should have saved addresses or add form",
                checkoutPage.hasSavedAddresses() || checkoutPage.isAddNewAddressFormVisible());
    }

    @Then("payment options should be displayed")
    public void paymentOptionsShouldBeDisplayed() {
        Assert.assertTrue("At least one payment option should be available",
                checkoutPage.getPaymentOptionsCount() > 0);
    }
}
