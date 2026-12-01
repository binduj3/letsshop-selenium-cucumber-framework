@login
Feature: Login

  @smoke @LOG-02
  Scenario: Successful login with valid credentials
    Given the user is on the login page
    When the user logs in with valid credentials
    Then the user is taken to dashboard page

  @regression @LOG-03
  Scenario Outline: Login fails with invalid credentials
    Given the user is on the login page
    When the user logs in with email "<email>" and password "<password>"
    Then the login error "Incorrect email or password." is shown
    Examples:
      | case                  | email                         | password  |
      | wrong password        | rahulshettyacademy | Wrong@123 |
      | unregistered email    | unknown@example.com           | Wrong@123 |
      | badly formatted email | user@example                  | Wrong@123 |


  @regression @LOG-04
  Scenario Outline: Login fails with empty credentials
    Given the user is on the login page
    When the user logs in with email "<email>" and password "<password>"
    Then the login error "<errorMessage>" is shown "<field>"
    Examples:
      | case           | email               | password  | errorMessage          | field    |
      | empty email    |                     | Wrong@123 | *Email is required    | email    |
      | empty password | unknown@example.com |           | *Password is required | password |