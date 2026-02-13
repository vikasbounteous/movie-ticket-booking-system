Feature: End-to-end movie ticket booking

  Scenario: Login and book movie ticket successfully
    Given user opens login page
    When user logs in with valid credentials
    Then user should be redirected to movie booking page
    When user selects movie and seat
    And user books the ticket
    Then booking should be successful
