package com.flipkart.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class SearchPage extends BasePage {

    // ── Locators ──────────────────────────────────────────────────────────────
    @FindBy(css = "div.slAVV4")
    private List<WebElement> productCards;

    @FindBy(css = "div.KzDlHZ")
    private List<WebElement> productTitles;

    @FindBy(css = "div.Nx9bqj")
    private List<WebElement> productPrices;

    @FindBy(css = "div._1sdMkc.LFEi7Z")
    private List<WebElement> productRatings;

    @FindBy(css = "div._1G0WLw.fakeFlex")
    private WebElement filterPanel;

    @FindBy(css = "div._1HMVcV")
    private List<WebElement> filterOptions;

    @FindBy(css = "li.czgPAM")
    private List<WebElement> sortOptions;

    @FindBy(css = "a._9BXcRk")
    private WebElement nextPageButton;

    @FindBy(css = "span._2Tpdn3")
    private WebElement resultCountLabel;

    @FindBy(css = "input.Pke_EE")
    private WebElement searchBox;

    @FindBy(css = "button.L0Z3Pu")
    private WebElement searchButton;

    // ── Constructor ───────────────────────────────────────────────────────────
    public SearchPage() {
        super();
    }

    // ── Actions ───────────────────────────────────────────────────────────────
    public SearchPage searchFor(String product) {
        type(searchBox, product);
        click(searchButton);
        return new SearchPage();
    }

    public ProductPage clickProductAtIndex(int index) {
        scrollToElement(productCards.get(index));
        click(productCards.get(index));
        switchToNewTab();
        return new ProductPage();
    }

    public ProductPage clickFirstProduct() {
        return clickProductAtIndex(0);
    }

    public void applyFilter(String filterName) {
        filterOptions.stream()
                .filter(f -> f.getText().equalsIgnoreCase(filterName))
                .findFirst()
                .ifPresent(this::click);
    }

    public void goToNextPage() {
        if (isDisplayed(nextPageButton)) {
            click(nextPageButton);
        }
    }

    private void switchToNewTab() {
        String original = driver.getWindowHandle();
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(original)) {
                driver.switchTo().window(handle);
                break;
            }
        }
    }

    // ── Assertions ────────────────────────────────────────────────────────────
    public boolean hasResults()                     { return !productCards.isEmpty(); }
    public int     getResultCount()                 { return productCards.size(); }
    public String  getFirstProductTitle()           { return productTitles.isEmpty() ? "" : getText(productTitles.get(0)); }
    public String  getFirstProductPrice()           { return productPrices.isEmpty() ? "" : getText(productPrices.get(0)); }
    public boolean isFilterPanelDisplayed()         { return isDisplayed(filterPanel); }

    public boolean isProductDisplayed(String keyword) {
        return productTitles.stream()
                .map(WebElement::getText)
                .anyMatch(t -> t.toLowerCase().contains(keyword.toLowerCase()));
    }

    public List<String> getAllProductTitles() {
        return productTitles.stream().map(WebElement::getText).toList();
    }
}
