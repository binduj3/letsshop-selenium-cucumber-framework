Feature: Order History
  A logged-in customer can see the orders they placed.

  @HYB-01 @hybrid @regression
  Scenario: An order created through the API appears in order history
    Given the user is logged in through the API
    And the user creates an order for "ADIDAS ORIGINAL" to "India" through the API
    When the user opens the order history
    Then the orders appear in the order history

