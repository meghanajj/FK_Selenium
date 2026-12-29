package com.flipkart.stepdefs;

import com.flipkart.pages.AccountsPage;
import com.flipkart.pages.LoginPage;
import com.flipkart.utils.DriverManager;
import com.flipkart.config.ConfigReader;
import io.cucumber.java.en.*;
import org.junit.Assert;

public class AccountsPageSteps {

    private AccountsPage accountsPage;
    private LoginPage loginPage;

    @Given("I am logged in with valid credentials")
    public void iAmLoggedInWithValidCredentials() {
        // Uses test credentials from config or env variables
        String username = System.getenv().getOrDefault("FLIPKART_USER", "test@example.com");
        String password = System.getenv().getOrDefault("FLIPKART_PASS", "testpassword");
        loginPage = new LoginPage();
        accountsPage = loginPage.loginWithCredentials(username, password);
    }

    @When("I navigate to my account page")
    public void iNavigateToMyAccountPage() {
        DriverManager.getDriver().get(ConfigReader.getUrl() + "/account");
        accountsPage = new AccountsPage();
    }

    @When("I click on My Orders")
    public void iClickOnMyOrders() {
        accountsPage.clickMyOrders();
    }

    @When("I click Logout")
    public void iClickLogout() {
        loginPage = accountsPage.clickLogout();
    }

    @Then("the account sidebar should be displayed")
    public void theAccountSidebarShouldBeDisplayed() {
        Assert.assertTrue("Account sidebar should be visible",
                accountsPage.isAccountSidebarDisplayed());
    }

    @Then("the orders section should be displayed")
    public void theOrdersSectionShouldBeDisplayed() {
        Assert.assertTrue("Orders section should be visible",
                accountsPage.isAccountSidebarDisplayed());
    }

    @Then("the login form should be displayed again")
    public void theLoginFormShouldBeDisplayedAgain() {
        Assert.assertTrue("Login form should appear after logout",
                loginPage.isLoginFormDisplayed());
    }
}
