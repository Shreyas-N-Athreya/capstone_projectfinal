Feature: Case Study 4 - Book purchase until add to cart

  Scenario Outline: Case4 - Search book and add to cart
    Given I open the login page
    When I login with username "<username>" and password "<password>"
    And I navigate to the "Books" category
    And I open book "<book>"
    And I add the item to cart
    Then I should see the add-to-cart success message

    Examples:
      | username        | password | book                  |
      | abxd@gmail.com  | 987654   | Computing and Internet |
