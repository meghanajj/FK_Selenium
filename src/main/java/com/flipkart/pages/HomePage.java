package com.flipkart.pages;

import com.flipkart.config.ConfigReader;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    // ── Locators ──────────────────────────────────────────────────────────────
    @FindBy(css = "input.Pke_EE")
    private WebElement searchBox;

    @FindBy(css = "button.L0Z3Pu")
    private WebElement searchButton;

    @FindBy(css = "button._2KpZ6l._2doB4z")
    private WebElement closeLoginPopupButton;

    @FindBy(css = "img.s5Yzmu")
    private WebElement flipkartLogo;

    @FindBy(css = "a._2AkmmA._1LctnI")
    private WebElement loginLink;

    @FindBy(css = "div._3o3dBR")
    private WebElement accountMenu;

    @FindBy(css = "span._1sdMkc.LFEi7Z")
    private WebElement cartIcon;

    @FindBy(css = "div.nMZ0LO")
    private WebElement bannerCarousel;

    @FindBy(css = "div._4BJ2V")
    private WebElement categorySection;

    // ── Constructor ───────────────────────────────────────────────────────────
    public HomePage() {
        super();
    }

    // ── Actions ───────────────────────────────────────────────────────────────
    public void navigateTo() {
        driver.get(ConfigReader.getUrl());
    }

    public void closeLoginPopupIfPresent() {
        try {
            Thread.sleep(2000);
            if (isDisplayed(closeLoginPopupButton)) {
                click(closeLoginPopupButton);
            }
        } catch (Exception e) {
            // Popup not present, continue
        }
    }

    public SearchPage searchFor(String product) {
        type(searchBox, product);
        click(searchButton);
        return new SearchPage();
    }

    public LoginPage clickLogin() {
        click(loginLink);
        return new LoginPage();
    }

    public CartPage clickCart() {
        click(cartIcon);
        return new CartPage();
    }

    // ── Assertions ────────────────────────────────────────────────────────────
    public boolean isLogoDisplayed()        { return isDisplayed(flipkartLogo); }
    public boolean isSearchBoxDisplayed()   { return isDisplayed(searchBox); }
    public boolean isBannerDisplayed()      { return isDisplayed(bannerCarousel); }
    public boolean isCategorySectionDisplayed() { return isDisplayed(categorySection); }
    public String  getPageTitle()           { return driver.getTitle(); }
}
