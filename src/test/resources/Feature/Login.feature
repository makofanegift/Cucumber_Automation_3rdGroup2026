@login
Feature: Login

  @validLogin
  Scenario Outline: Login to Ndosi Automation Webside with valid username and password
    Given I am on home page
    And I click login button
    And I enter username <username>
    And I enter password <password>
    When I click submit button
    Then I should be logged in successfully


    Examples:
      | username | password |
      | admin@gmail.com | @12345678 |


#  @invalidLogin
#  Scenario Outline: Login to Ndosi Automation Webside with invalid username and password
#    Given I am on home page
#    And I click login button
#    And I enter username <username>
#    And I enter password <password>
#    When I click submit button
#    Then I should get an error message
#
#
#    Examples:
#      | username | password |
#      | admin1@gmail.com | @123456789 |



