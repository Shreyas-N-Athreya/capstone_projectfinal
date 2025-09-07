Feature: Case Study 1 - Home page links and product details

  Scenario: Case1 Positive - Navigate to Books category and see products
    Given I open the home page
    When I navigate to the "Books" category
    Then I should see product listings on category page

  Scenario: Case1 Negative - Detect broken images on home page
    Given I open the home page
    Then I should not see broken images on the page
