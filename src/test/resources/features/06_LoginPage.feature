Feature: Flipkart Login Page
  As a user
  I want to log into my Flipkart account
  So that I can access my orders and profile

  @smoke @login
  Scenario: Login form is displayed on clicking login
    Given I navigate to Flipkart home page
    When I click on the Login button
    Then the login form should be displayed

  @smoke @login
  Scenario: Error message shown for invalid credentials
    Given I navigate to Flipkart home page
    When I click on the Login button
    And I enter mobile number "9999999999"
    Then an error or OTP prompt should be shown

  @regression @login
  Scenario: Forgot password link is visible
    Given I navigate to Flipkart home page
    When I click on the Login button
    Then the forgot password link should be visible
