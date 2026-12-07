@api
Feature: Orders API

  @API-02
  Scenario: Create and delete an order through the API
    Given the user logs in through the API
    When the user creates an order for "ADIDAS ORIGINAL" to "India" through the API
    Then an order ID is returned
    When the user deletes the order through the API
    Then the order is deleted