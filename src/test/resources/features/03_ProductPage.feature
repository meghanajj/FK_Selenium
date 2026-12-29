Feature: Flipkart Product Page
  As a user
  I want to view product details
  So that I can make an informed purchase decision

  Background:
    Given I am on the Flipkart home page with popup closed

  @smoke @product
  Scenario: Product title and price are displayed
    When I search for "iPhone 15"
    And I click on the first search result
    Then the product title should be displayed
    And the product price should be displayed

  @smoke @product
  Scenario: Add to Cart and Buy Now buttons are present
    When I search for "Samsung Galaxy"
    And I click on the first search result
    Then the Add to Cart button should be visible
    And the Buy Now button should be visible

  @regression @product
  Scenario: Product rating is displayed
    When I search for "Sony Headphones"
    And I click on the first search result
    Then the product rating should be displayed

  @regression @product
  Scenario: Delivery information is shown
    When I search for "OnePlus"
    And I click on the first search result
    Then the delivery info should be displayed
