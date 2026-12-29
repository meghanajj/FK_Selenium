Feature: Flipkart Home Page
  As a user visiting Flipkart
  I want to see the landing page properly
  So that I can navigate to different sections

  @smoke @home
  Scenario: Verify home page loads successfully
    Given I navigate to Flipkart home page
    Then the Flipkart logo should be displayed
    And the search box should be visible
    And the page title should contain "Flipkart"

  @smoke @home
  Scenario: Verify home page banner is displayed
    Given I navigate to Flipkart home page
    Then the banner carousel should be displayed

  @regression @home
  Scenario: Verify category section is visible
    Given I navigate to Flipkart home page
    Then the category section should be displayed
