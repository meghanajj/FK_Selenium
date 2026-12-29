package com.flipkart.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class SearchResultsPage extends BasePage {

    @FindBy(css = "div.slAVV4")
    private List<WebElement> searchResults;

    @FindBy(css = "div.KzDlHZ")
    private List<WebElement> productTitles;

    @FindBy(css = "div.Nx9bqj")
    private List<WebElement> productPrices;

    @FindBy(css = "div._1sdMkc.LFEi7Z")
    private List<WebElement> productRatings;

    @FindBy(css = "a.BVG_6j")
    private List<WebElement> sortOptions;

    @FindBy(css = "div._1G0WLw.fakeFlex")
    private WebElement filterPanel;

    public SearchResultsPage() {
        super();
    }

    public int getResultCount() {
        return searchResults.size();
    }

    public boolean hasResults() {
        return !searchResults.isEmpty();
    }

    public String getFirstProductTitle() {
        if (!productTitles.isEmpty()) {
            return getText(productTitles.get(0));
        }
        return "";
    }

    public String getFirstProductPrice() {
        if (!productPrices.isEmpty()) {
            return getText(productPrices.get(0));
        }
        return "";
    }

    public ProductPage clickFirstProduct() {
        if (!searchResults.isEmpty()) {
            scrollToElement(searchResults.get(0));
            click(searchResults.get(0));
            // Switch to new tab if opened
            String originalWindow = driver.getWindowHandle();
            for (String window : driver.getWindowHandles()) {
                if (!window.equals(originalWindow)) {
                    driver.switchTo().window(window);
                    break;
                }
            }
        }
        return new ProductPage();
    }

    public List<String> getAllProductTitles() {
        return productTitles.stream()
                .map(WebElement::getText)
                .toList();
    }

    public boolean isProductDisplayed(String productName) {
        return getAllProductTitles().stream()
                .anyMatch(title -> title.toLowerCase().contains(productName.toLowerCase()));
    }
}
