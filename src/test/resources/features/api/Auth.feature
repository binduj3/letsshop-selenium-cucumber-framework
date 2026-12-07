@api
Feature: Authentication api

  @API-01
  Scenario: Login through API
    When the user logs in through the API
    Then a token and user id are returned
