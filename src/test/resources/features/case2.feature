Feature: Case Study 2 - Login

  Scenario Outline: Case2 Positive - Login with valid credentials
    Given I open the login page
    When I login with username "<username>" and password "<password>"
    Then I should see logout link

    Examples:
      | username           | password  |
      | abxd@gmail.com  | 987654 |

  Scenario Outline: Case2 Negative - Invalid credentials show error
    Given I open the login page
    When I login with username "<username>" and password "<password>"
    Then I should see login error message

    Examples:
      | username       | password |
      | invalid@demo.com | wrong123 |
