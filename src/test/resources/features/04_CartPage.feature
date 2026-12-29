Feature: Flipkart Cart Page
  As a user
  I want to manage my shopping cart
  So that I can review items before purchasing

  Background:
    Given I am on the Flipkart home page with popup closed

  @smoke @cart
  Scenario: Add a product to cart
    When I search for "Boat Earphones"
    And I click on the first search result
    And I click Add to Cart on the product page
    Then the cart page should be displayed
    And the cart should not be empty

  @regression @cart
  Scenario: Cart shows total amount
    When I search for "Wireless Mouse"
    And I click on the first search result
    And I click Add to Cart on the product page
    Then the total amount should be displayed on cart page

  @regression @cart
  Scenario: Price details section is visible in cart
    When I search for "USB Hub"
    And I click on the first search result
    And I click Add to Cart on the product page
    Then the price details section should be displayed
