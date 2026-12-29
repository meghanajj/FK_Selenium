package com.flipkart.stepdefs;

import com.flipkart.pages.ProductPage;
import com.flipkart.pages.SearchPage;
import io.cucumber.java.en.*;
import org.junit.Assert;

public class ProductPageSteps {

    private SearchPage searchPage;
    private ProductPage productPage;

    // searchPage is shared via SearchPageSteps (same scenario context)
    public void setSearchPage(SearchPage page) { this.searchPage = page; }

    @When("I click on the first search result")
    public void iClickOnTheFirstSearchResult() {
        // SearchPage is injected from shared context via PicoContainer in real setup
        // For simplicity, re-using the last searchPage set in SearchPageSteps
        productPage = new SearchPage().clickFirstProduct();
    }

    @Then("the product title should be displayed")
    public void theProductTitleShouldBeDisplayed() {
        String title = productPage.getProductTitle();
        Assert.assertFalse("Product title should not be empty", title.isEmpty());
        System.out.println("Product: " + title);
    }

    @Then("the product price should be displayed")
    public void theProductPriceShouldBeDisplayed() {
        String price = productPage.getProductPrice();
        Assert.assertFalse("Product price should not be empty", price.isEmpty());
        System.out.println("Price: " + price);
    }

    @Then("the Add to Cart button should be visible")
    public void theAddToCartButtonShouldBeVisible() {
        Assert.assertTrue("Add to Cart button should be visible", productPage.isAddToCartDisplayed());
    }

    @Then("the Buy Now button should be visible")
    public void theBuyNowButtonShouldBeVisible() {
        Assert.assertTrue("Buy Now button should be visible", productPage.isBuyNowDisplayed());
    }

    @Then("the product rating should be displayed")
    public void theProductRatingShouldBeDisplayed() {
        Assert.assertFalse("Product rating should not be empty",
                productPage.getProductRating().isEmpty());
    }

    @Then("the delivery info should be displayed")
    public void theDeliveryInfoShouldBeDisplayed() {
        Assert.assertFalse("Delivery info should not be empty",
                productPage.getDeliveryInfo().isEmpty());
    }
}
