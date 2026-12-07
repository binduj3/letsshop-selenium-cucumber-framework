@registration
Feature: Registration

  @REG-02
  Scenario: New user registers successfully
    Given the user is on the registration page
    When the user registers with the following details
      | firstName | lastName | phone      | occupation | gender | password   |
      | Test      | User     | 9876543210 | Engineer   | Female | Test@12345 |
    Then the account is created successfully

 @REG-10
  Scenario: Newly registered user can log in (user from JSON test data)
    Given a new user is registered from the test data file
    When the user logs in with the new account
    Then the user is taken to the dashboard page

  @REG-11
  Scenario: Newly registered user can log in (generated user data)
    Given a new user is registered with generated data
    When the user logs in with the new account
    Then the user is taken to the dashboard page