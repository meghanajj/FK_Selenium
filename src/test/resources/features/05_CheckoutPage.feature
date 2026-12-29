Feature: Flipkart Checkout Page
  As a logged-in user
  I want to complete the checkout process
  So that I can place an order

  @smoke @checkout
  Scenario: Checkout page shows order summary
    Given I am logged in with valid credentials
    And I have a product in my cart
    When I click Place Order
    Then the order summary should be displayed

  @regression @checkout
  Scenario: Checkout page shows address section
    Given I am logged in with valid credentials
    And I have a product in my cart
    When I click Place Order
    Then the address section should be displayed

  @regression @checkout
  Scenario: Payment options are available
    Given I am logged in with valid credentials
    And I have a product in my cart
    When I click Place Order
    And I proceed past the address step
    Then payment options should be displayed
