package com.flipkart.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class ProductPage extends BasePage {

    // ── Locators ──────────────────────────────────────────────────────────────
    @FindBy(css = "span.VU-ZEz")
    private WebElement productTitle;

    @FindBy(css = "div.Nx9bqj.CxhGGd")
    private WebElement productPrice;

    @FindBy(css = "div.XqNaEd")
    private WebElement productRating;

    @FindBy(css = "span.Ob1uZN")
    private WebElement ratingCount;

    @FindBy(css = "button.QqFHMw")
    private WebElement addToCartButton;

    @FindBy(css = "a.cf-rgKu._2LwJMz")
    private WebElement buyNowButton;

    @FindBy(css = "div._3VFTQ6")
    private WebElement deliveryInfo;

    @FindBy(css = "div._3dqCbP")
    private List<WebElement> productImages;

    @FindBy(css = "div._3nPA3R")
    private List<WebElement> offersList;

    @FindBy(css = "div._1AtVbE")
    private List<WebElement> specifications;

    @FindBy(css = "div._3yOvka")
    private WebElement sellerName;

    @FindBy(css = "div.col.epqiDv")
    private List<WebElement> highlightsList;

    // ── Constructor ───────────────────────────────────────────────────────────
    public ProductPage() {
        super();
    }

    // ── Actions ───────────────────────────────────────────────────────────────
    public CartPage clickAddToCart() {
        click(addToCartButton);
        return new CartPage();
    }

    public CheckoutPage clickBuyNow() {
        click(buyNowButton);
        return new CheckoutPage();
    }

    public void clickProductImage(int index) {
        if (index < productImages.size()) {
            click(productImages.get(index));
        }
    }

    // ── Assertions ────────────────────────────────────────────────────────────
    public String  getProductTitle()        { return getText(productTitle); }
    public String  getProductPrice()        { return getText(productPrice); }
    public String  getProductRating()       { return getText(productRating); }
    public String  getRatingCount()         { return getText(ratingCount); }
    public String  getDeliveryInfo()        { return isDisplayed(deliveryInfo) ? getText(deliveryInfo) : ""; }
    public String  getSellerName()          { return isDisplayed(sellerName) ? getText(sellerName) : ""; }
    public boolean isAddToCartDisplayed()   { return isDisplayed(addToCartButton); }
    public boolean isBuyNowDisplayed()      { return isDisplayed(buyNowButton); }
    public int     getOffersCount()         { return offersList.size(); }
    public int     getImagesCount()         { return productImages.size(); }

    public List<String> getHighlights() {
        return highlightsList.stream().map(WebElement::getText).toList();
    }
}
