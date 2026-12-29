Feature: Flipkart Search and Browse
  As a user
  I want to search and browse products
  So that I can find what I need

  Background:
    Given I am on the Flipkart home page with popup closed

  @smoke @search
  Scenario: Search for a product returns results
    When I search for "iPhone 15"
    Then search results should be displayed
    And the results should contain "iPhone"

  @smoke @search
  Scenario: Search result shows product title and price
    When I search for "Samsung TV"
    Then search results should be displayed
    And the first product title should not be empty
    And the first product price should not be empty

  @regression @search
  Scenario: Filter panel is available on search results
    When I search for "Laptop"
    Then the filter panel should be displayed

  @regression @search
  Scenario Outline: Search for multiple product categories
    When I search for "<product>"
    Then search results should be displayed

    Examples:
      | product         |
      | Headphones      |
      | Nike Shoes      |
      | Washing Machine |
      | Smart Watch     |
