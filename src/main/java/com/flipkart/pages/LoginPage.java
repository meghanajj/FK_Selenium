package com.flipkart.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    // ── Locators ──────────────────────────────────────────────────────────────
    @FindBy(css = "input._2IX_2-[type='text']")
    private WebElement mobileOrEmailField;

    @FindBy(css = "input._2IX_2- [type='password']")
    private WebElement passwordField;

    @FindBy(css = "button._2KpZ6l.VJZDxU")
    private WebElement loginButton;

    @FindBy(css = "button._2KpZ6l._2LwJMz")
    private WebElement requestOtpButton;

    @FindBy(css = "span._2bewFm")
    private WebElement errorMessage;

    @FindBy(css = "a._1Nav4p")
    private WebElement forgotPasswordLink;

    @FindBy(css = "div._2qNbR5")
    private WebElement loginWithOtpToggle;

    @FindBy(css = "div.login-form-title")
    private WebElement loginFormTitle;

    @FindBy(css = "div._3Jotlo")
    private WebElement loginFormContainer;

    // ── Constructor ───────────────────────────────────────────────────────────
    public LoginPage() {
        super();
    }

    // ── Actions ───────────────────────────────────────────────────────────────
    public void enterMobileOrEmail(String value) {
        type(mobileOrEmailField, value);
    }

    public void enterPassword(String password) {
        type(passwordField, password);
    }

    public AccountsPage clickLogin() {
        click(loginButton);
        return new AccountsPage();
    }

    public void clickRequestOtp() {
        click(requestOtpButton);
    }

    public void clickForgotPassword() {
        click(forgotPasswordLink);
    }

    public void clickLoginWithOtp() {
        click(loginWithOtpToggle);
    }

    public AccountsPage loginWithCredentials(String mobileOrEmail, String password) {
        enterMobileOrEmail(mobileOrEmail);
        click(requestOtpButton); // proceeds to password step
        enterPassword(password);
        return clickLogin();
    }

    // ── Assertions ────────────────────────────────────────────────────────────
    public boolean isLoginFormDisplayed()   { return isDisplayed(loginFormContainer); }
    public boolean isErrorMessageDisplayed(){ return isDisplayed(errorMessage); }
    public String  getErrorMessage()        { return isDisplayed(errorMessage) ? getText(errorMessage) : ""; }
}
