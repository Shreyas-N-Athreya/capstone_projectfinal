Feature: Case Study 3 - Registration

  Scenario Outline: Case3 Positive - Register with valid details
    Given I open the registration page
    When I register with name "<name>" email "<email>" password "<password>"
    Then I should see registration success message

    Examples:
      | name     | email               | password  |
      | John Doe | john_base@demo.com  | Pass1234  |

  Scenario Outline: Case3 Negative - Duplicate email
    Given I open the registration page
    When I register with name "<name>" email "<email>" password "<password>"
    Then I should see duplicate email warning

    Examples:
      | name    | email              | password  |
      | Shreyas | testuser@demo.com  | Password1 |
