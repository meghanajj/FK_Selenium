package com.flipkart.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class AccountsPage extends BasePage {

    // ── Locators ──────────────────────────────────────────────────────────────
    @FindBy(css = "div._2KMD3v span")
    private WebElement accountUsername;

    @FindBy(css = "a[href='/account/profile']")
    private WebElement myProfileLink;

    @FindBy(css = "a[href='/account/orders']")
    private WebElement myOrdersLink;

    @FindBy(css = "a[href='/wishlist']")
    private WebElement myWishlistLink;

    @FindBy(css = "a[href='/account/savedCards']")
    private WebElement savedCardsLink;

    @FindBy(css = "a[href='/account/savedUpi']")
    private WebElement savedUpiLink;

    @FindBy(css = "a[href='/account/addresses']")
    private WebElement manageAddressesLink;

    @FindBy(css = "button._2KpZ6l._2LwJMz._3LKaAA")
    private WebElement logoutButton;

    @FindBy(css = "div._3wFEBM")
    private List<WebElement> recentOrders;

    @FindBy(css = "div._2hmjZN")
    private WebElement accountSidebar;

    @FindBy(css = "input[name='displayName']")
    private WebElement displayNameField;

    @FindBy(css = "input[name='email']")
    private WebElement emailField;

    @FindBy(css = "button._2KpZ6l.VJZDxU[type='submit']")
    private WebElement saveProfileButton;

    // ── Constructor ───────────────────────────────────────────────────────────
    public AccountsPage() {
        super();
    }

    // ── Actions ───────────────────────────────────────────────────────────────
    public void clickMyOrders() {
        click(myOrdersLink);
    }

    public void clickMyProfile() {
        click(myProfileLink);
    }

    public void clickMyWishlist() {
        click(myWishlistLink);
    }

    public void clickManageAddresses() {
        click(manageAddressesLink);
    }

    public void clickSavedCards() {
        click(savedCardsLink);
    }

    public void updateDisplayName(String newName) {
        type(displayNameField, newName);
        click(saveProfileButton);
    }

    public LoginPage clickLogout() {
        click(logoutButton);
        return new LoginPage();
    }

    // ── Assertions ────────────────────────────────────────────────────────────
    public boolean isAccountSidebarDisplayed()  { return isDisplayed(accountSidebar); }
    public boolean isLogoutButtonDisplayed()    { return isDisplayed(logoutButton); }
    public String  getAccountUsername()         { return isDisplayed(accountUsername) ? getText(accountUsername) : ""; }
    public int     getRecentOrderCount()        { return recentOrders.size(); }
    public boolean hasRecentOrders()            { return !recentOrders.isEmpty(); }
}
