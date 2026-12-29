package com.flipkart.stepdefs;

import com.flipkart.pages.HomePage;
import com.flipkart.utils.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.junit.Assert;

public class HomePageSteps {

    private HomePage homePage;

    @Before
    public void setUp() {
        DriverManager.initDriver();
        homePage = new HomePage();
    }

    @After
    public void tearDown() {
        DriverManager.quitDriver();
    }

    @Given("I navigate to Flipkart home page")
    public void iNavigateToFlipkartHomePage() {
        homePage.navigateTo();
    }

    @Then("the Flipkart logo should be displayed")
    public void theFlipkartLogoShouldBeDisplayed() {
        Assert.assertTrue("Flipkart logo should be visible", homePage.isLogoDisplayed());
    }

    @Then("the search box should be visible")
    public void theSearchBoxShouldBeVisible() {
        Assert.assertTrue("Search box should be visible", homePage.isSearchBoxDisplayed());
    }

    @Then("the page title should contain {string}")
    public void thePageTitleShouldContain(String keyword) {
        Assert.assertTrue("Page title should contain: " + keyword,
                homePage.getPageTitle().contains(keyword));
    }

    @Then("the banner carousel should be displayed")
    public void theBannerCarouselShouldBeDisplayed() {
        Assert.assertTrue("Banner carousel should be visible", homePage.isBannerDisplayed());
    }

    @Then("the category section should be displayed")
    public void theCategorySectionShouldBeDisplayed() {
        Assert.assertTrue("Category section should be visible", homePage.isCategorySectionDisplayed());
    }
}
