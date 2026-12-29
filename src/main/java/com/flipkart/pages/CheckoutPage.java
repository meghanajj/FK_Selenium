package com.flipkart.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class CheckoutPage extends BasePage {

    // ── Locators ──────────────────────────────────────────────────────────────
    @FindBy(css = "div._2iFmJw")
    private List<WebElement> savedAddresses;

    @FindBy(css = "input[name='firstName']")
    private WebElement firstNameField;

    @FindBy(css = "input[name='lastName']")
    private WebElement lastNameField;

    @FindBy(css = "input[name='addressLine1']")
    private WebElement addressLine1Field;

    @FindBy(css = "input[name='addressLine2']")
    private WebElement addressLine2Field;

    @FindBy(css = "input[name='city']")
    private WebElement cityField;

    @FindBy(css = "input[name='state']")
    private WebElement stateField;

    @FindBy(css = "input[name='pincode']")
    private WebElement pincodeField;

    @FindBy(css = "input[name='mobileNum']")
    private WebElement phoneField;

    @FindBy(css = "button._2KpZ6l.Cz_Azf._2d-Mxe")
    private WebElement saveAndDeliverButton;

    @FindBy(css = "div._3g_4Ub")
    private List<WebElement> paymentOptions;

    @FindBy(css = "div._1ExIHB")
    private WebElement orderSummarySection;

    @FindBy(css = "div._3frwVH")
    private WebElement totalPriceLabel;

    @FindBy(css = "button._2KpZ6l._3Bkfvz._3f8fRk")
    private WebElement continueButton;

    @FindBy(css = "div._3_6Uyw.rah-animate-height")
    private WebElement addNewAddressForm;

    @FindBy(css = "span._2Rjaao")
    private WebElement addNewAddressLink;

    // ── Constructor ───────────────────────────────────────────────────────────
    public CheckoutPage() {
        super();
    }

    // ── Actions ───────────────────────────────────────────────────────────────
    public void selectSavedAddressAtIndex(int index) {
        if (index < savedAddresses.size()) {
            click(savedAddresses.get(index));
        }
    }

    public void clickAddNewAddress() {
        click(addNewAddressLink);
    }

    public void fillNewAddress(String firstName, String lastName, String address,
                               String city, String state, String pincode, String phone) {
        type(firstNameField, firstName);
        type(lastNameField, lastName);
        type(addressLine1Field, address);
        type(cityField, city);
        type(stateField, state);
        type(pincodeField, pincode);
        type(phoneField, phone);
    }

    public void clickSaveAndDeliver() {
        click(saveAndDeliverButton);
    }

    public void selectPaymentOption(String optionName) {
        paymentOptions.stream()
                .filter(o -> o.getText().equalsIgnoreCase(optionName))
                .findFirst()
                .ifPresent(this::click);
    }

    public void clickContinue() {
        click(continueButton);
    }

    // ── Assertions ────────────────────────────────────────────────────────────
    public boolean hasSavedAddresses()          { return !savedAddresses.isEmpty(); }
    public int     getSavedAddressCount()       { return savedAddresses.size(); }
    public boolean isOrderSummaryDisplayed()    { return isDisplayed(orderSummarySection); }
    public boolean isAddNewAddressFormVisible() { return isDisplayed(addNewAddressForm); }
    public String  getTotalPrice()              { return isDisplayed(totalPriceLabel) ? getText(totalPriceLabel) : ""; }
    public int     getPaymentOptionsCount()     { return paymentOptions.size(); }
}
