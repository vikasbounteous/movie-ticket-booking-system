Feature: End-to-end movie ticket booking

  Scenario: Login and book movie ticket successfully
    Given user opens login page
    When user logs in with valid credentials
    Then user should be redirected to movie booking page
    When user selects movie and seat
    And user books the ticket
    Then booking should be successful

  Scenario Outline: Login and book movie ticket successfully for multiple options
    Given user opens login page
    When user logs in with valid credentials
    Then user should be redirected to movie booking page
    When user selects movie "<movie>" and seat "<seat>"
    And user books the ticket
    Then booking should be successful

    Examples:
      | movie    | seat   |
      | Avengers | Seat 1 |
      | Avatar   | Seat 2 |

  Scenario: Login fails with invalid credentials
    Given user opens login page
    When user logs in with invalid credentials
    Then user should see invalid credentials message
