Feature: Login Functionality

  @regression
  Scenario Outline: Login with different users
    Given I navigate to the login page
    When I enter username "<username>" and password "<password>"
    Then I should see login result "<result>"

    Examples: Valid Login
      | username           | password          | result  |
      | rahulshettyacademy | Learning@830$3mK2 | success |

    Examples: Invalid Login
      | username | password | result  |
      | user1    | pass1    | failure |
      | user2    | pass2    | failure |
