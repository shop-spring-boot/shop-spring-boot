Feature: UC-01 Borrow book

  Background:
    Given member "s1234" holds a valid university card
    And the IdP authenticates card "s1234"

  Scenario: Main success scenario
    Given copy "C-778" of "Clean Code" is AVAILABLE
    And "s1234" has an outstanding fine of 0.00
    When "s1234" borrows copy "C-778"
    Then a loan for "C-778" exists with due date 28 days from today
    And copy "C-778" is marked ON_LOAN

  Scenario: 2a IdP rejects the card
    Given the IdP rejects card "s1234"
    When "s1234" attempts to borrow copy "C-778"
    Then no loan record is created
    And copy "C-778" remains AVAILABLE

  Scenario: 3a Outstanding fine above the limit
    Given "s1234" owes a fine of 12.50
    When "s1234" borrows copy "C-778"
    Then the loan is refused with reason FINE_LIMIT
    And copy "C-778" is still AVAILABLE

  Scenario: 5a Copy reserved for another member
    Given copy "C-778" is reserved for "s9999"
    When "s1234" borrows copy "C-778"
    Then the loan is refused with reason RESERVED
    And no loan record is created
