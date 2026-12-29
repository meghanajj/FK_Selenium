package com.flipkart.stepdefs;

import com.flipkart.pages.CartPage;
import com.flipkart.pages.ProductPage;
import io.cucumber.java.en.*;
import org.junit.Assert;

public class CartPageSteps {

    private CartPage cartPage;
    private ProductPage productPage;

    @When("I click Add to Cart on the product page")
    public void iClickAddToCartOnProductPage() {
        productPage = new ProductPage();
        cartPage = productPage.clickAddToCart();
    }

    @Then("the cart page should be displayed")
    public void theCartPageShouldBeDisplayed() {
        Assert.assertTrue("Place Order button should be visible on cart page",
                cartPage.isPlaceOrderDisplayed());
    }

    @Then("the cart should not be empty")
    public void theCartShouldNotBeEmpty() {
        Assert.assertFalse("Cart should not be empty", cartPage.isCartEmpty());
    }

    @Then("the total amount should be displayed on cart page")
    public void theTotalAmountShouldBeDisplayed() {
        Assert.assertFalse("Total amount should not be empty",
                cartPage.getTotalAmount().isEmpty());
    }

    @Then("the price details section should be displayed")
    public void thePriceDetailsSectionShouldBeDisplayed() {
        Assert.assertTrue("Price details section should be visible",
                cartPage.isPriceDetailsDisplayed());
    }
}
