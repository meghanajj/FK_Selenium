Feature: Flipkart Product Search
  As a user
  I want to search for products on Flipkart
  So that I can find and view items I want to buy

  Background:
    Given I am on the Flipkart homepage

  @smoke
  Scenario: Search for a product successfully
    When I search for "iPhone 15"
    Then search results should be displayed
    And the results should contain "iPhone"

  @smoke
  Scenario: View product details
    When I search for "Samsung Galaxy"
    And I click on the first product
    Then the product title should be displayed
    And the product price should be displayed

  @regression
  Scenario Outline: Search for multiple products
    When I search for "<product>"
    Then search results should be displayed

    Examples:
      | product         |
      | Laptop          |
      | Headphones      |
      | Nike Shoes      |
      | Washing Machine |
