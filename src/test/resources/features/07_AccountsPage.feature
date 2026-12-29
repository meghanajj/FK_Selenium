Feature: Flipkart Accounts Page
  As a logged-in user
  I want to manage my account
  So that I can view orders, addresses, and profile

  @smoke @accounts
  Scenario: Account sidebar is displayed after login
    Given I am logged in with valid credentials
    When I navigate to my account page
    Then the account sidebar should be displayed

  @smoke @accounts
  Scenario: My Orders section is accessible
    Given I am logged in with valid credentials
    When I navigate to my account page
    And I click on My Orders
    Then the orders section should be displayed

  @regression @accounts
  Scenario: Logout works successfully
    Given I am logged in with valid credentials
    When I navigate to my account page
    And I click Logout
    Then the login form should be displayed again
