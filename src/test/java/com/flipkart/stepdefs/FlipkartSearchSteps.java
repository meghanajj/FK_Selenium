package com.flipkart.stepdefs;

import com.flipkart.pages.HomePage;
import com.flipkart.pages.ProductPage;
import com.flipkart.pages.SearchResultsPage;
import com.flipkart.utils.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.junit.Assert;

public class FlipkartSearchSteps {

    private HomePage homePage;
    private SearchResultsPage searchResultsPage;
    private ProductPage productPage;

    @Before
    public void setUp() {
        DriverManager.initDriver();
        homePage = new HomePage();
    }

    @After
    public void tearDown() {
        DriverManager.quitDriver();
    }

    @Given("I am on the Flipkart homepage")
    public void iAmOnTheFlipkartHomepage() {
        homePage.navigateTo();
        homePage.closeLoginPopupIfPresent();
        Assert.assertTrue("Homepage search box should be visible",
                homePage.isSearchBoxDisplayed());
    }

    @When("I search for {string}")
    public void iSearchFor(String product) {
        searchResultsPage = homePage.searchFor(product);
    }

    @Then("search results should be displayed")
    public void searchResultsShouldBeDisplayed() {
        Assert.assertTrue("Search results should be displayed",
                searchResultsPage.hasResults());
    }

    @Then("the results should contain {string}")
    public void theResultsShouldContain(String keyword) {
        Assert.assertTrue("Results should contain: " + keyword,
                searchResultsPage.isProductDisplayed(keyword));
    }

    @When("I click on the first product")
    public void iClickOnTheFirstProduct() {
        productPage = searchResultsPage.clickFirstProduct();
    }

    @Then("the product title should be displayed")
    public void theProductTitleShouldBeDisplayed() {
        String title = productPage.getProductTitle();
        Assert.assertFalse("Product title should not be empty", title.isEmpty());
        System.out.println("Product Title: " + title);
    }

    @Then("the product price should be displayed")
    public void theProductPriceShouldBeDisplayed() {
        String price = productPage.getProductPrice();
        Assert.assertFalse("Product price should not be empty", price.isEmpty());
        System.out.println("Product Price: " + price);
    }

    @Then("add to cart button should be visible")
    public void addToCartButtonShouldBeVisible() {
        Assert.assertTrue("Add to Cart button should be visible",
                productPage.isAddToCartDisplayed());
    }
}
