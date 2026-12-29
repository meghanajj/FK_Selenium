package com.flipkart.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class CartPage extends BasePage {

    // ── Locators ──────────────────────────────────────────────────────────────
    @FindBy(css = "div.col._2yB3Iu")
    private List<WebElement> cartItems;

    @FindBy(css = "span.B_NuCI")
    private List<WebElement> cartItemTitles;

    @FindBy(css = "div._30jeq3")
    private List<WebElement> cartItemPrices;

    @FindBy(css = "div._1REUG3")
    private WebElement totalAmount;

    @FindBy(css = "button._2KpZ6l.VJZDxU")
    private WebElement placeOrderButton;

    @FindBy(css = "div._2Rm4g6")
    private WebElement emptyCartMessage;

    @FindBy(css = "button.J-QBKP")
    private List<WebElement> removeButtons;

    @FindBy(css = "span._2B099V")
    private List<WebElement> quantityIncreaseButtons;

    @FindBy(css = "span._2A28qs")
    private List<WebElement> quantityDecreaseButtons;

    @FindBy(css = "span._3ORVAi")
    private List<WebElement> quantityValues;

    @FindBy(css = "div._3B3OzX")
    private WebElement priceDetailsSection;

    // ── Constructor ───────────────────────────────────────────────────────────
    public CartPage() {
        super();
    }

    // ── Actions ───────────────────────────────────────────────────────────────
    public CheckoutPage clickPlaceOrder() {
        click(placeOrderButton);
        return new CheckoutPage();
    }

    public void removeItemAtIndex(int index) {
        if (index < removeButtons.size()) {
            click(removeButtons.get(index));
        }
    }

    public void increaseQuantityAtIndex(int index) {
        if (index < quantityIncreaseButtons.size()) {
            click(quantityIncreaseButtons.get(index));
        }
    }

    public void decreaseQuantityAtIndex(int index) {
        if (index < quantityDecreaseButtons.size()) {
            click(quantityDecreaseButtons.get(index));
        }
    }

    // ── Assertions ────────────────────────────────────────────────────────────
    public boolean isCartEmpty()            { return isDisplayed(emptyCartMessage); }
    public int     getCartItemCount()       { return cartItems.size(); }
    public String  getTotalAmount()         { return isDisplayed(totalAmount) ? getText(totalAmount) : ""; }
    public boolean isPlaceOrderDisplayed()  { return isDisplayed(placeOrderButton); }
    public boolean isPriceDetailsDisplayed(){ return isDisplayed(priceDetailsSection); }

    public String getCartItemTitleAtIndex(int index) {
        return index < cartItemTitles.size() ? getText(cartItemTitles.get(index)) : "";
    }

    public String getCartItemPriceAtIndex(int index) {
        return index < cartItemPrices.size() ? getText(cartItemPrices.get(index)) : "";
    }

    public List<String> getAllCartItemTitles() {
        return cartItemTitles.stream().map(WebElement::getText).toList();
    }
}
