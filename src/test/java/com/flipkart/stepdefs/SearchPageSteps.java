package com.flipkart.stepdefs;

import com.flipkart.pages.HomePage;
import com.flipkart.pages.SearchPage;
import com.flipkart.utils.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.junit.Assert;

public class SearchPageSteps {

    private HomePage homePage;
    private SearchPage searchPage;

    @Before
    public void setUp() {
        DriverManager.initDriver();
        homePage = new HomePage();
    }

    @After
    public void tearDown() {
        DriverManager.quitDriver();
    }

    @Given("I am on the Flipkart home page with popup closed")
    public void iAmOnFlipkartHomePageWithPopupClosed() {
        homePage.navigateTo();
        homePage.closeLoginPopupIfPresent();
    }

    @When("I search for {string}")
    public void iSearchFor(String product) {
        searchPage = homePage.searchFor(product);
    }

    @Then("search results should be displayed")
    public void searchResultsShouldBeDisplayed() {
        Assert.assertTrue("Search results should be displayed", searchPage.hasResults());
    }

    @Then("the results should contain {string}")
    public void theResultsShouldContain(String keyword) {
        Assert.assertTrue("Results should contain: " + keyword, searchPage.isProductDisplayed(keyword));
    }

    @Then("the first product title should not be empty")
    public void theFirstProductTitleShouldNotBeEmpty() {
        Assert.assertFalse("First product title should not be empty",
                searchPage.getFirstProductTitle().isEmpty());
    }

    @Then("the first product price should not be empty")
    public void theFirstProductPriceShouldNotBeEmpty() {
        Assert.assertFalse("First product price should not be empty",
                searchPage.getFirstProductPrice().isEmpty());
    }

    @Then("the filter panel should be displayed")
    public void theFilterPanelShouldBeDisplayed() {
        Assert.assertTrue("Filter panel should be visible", searchPage.isFilterPanelDisplayed());
    }
}
