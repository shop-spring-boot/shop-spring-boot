Feature: UC-01 Borrow book

  Background:
    Given copy "C-778" of "Clean Code" is in the catalogue
    And the system is in service

  Scenario: Main success scenario
    Given copy "C-778" is on the shelf
    When member "s1234" presents a university card
    And the IdP authenticates "s1234"
    And "s1234" has no outstanding fine
    And "s1234" presents copy "C-778"
    And the copy may be lent to "s1234"
    Then a loan for "C-778" exists with due date 28 days from today
    And copy "C-778" is marked ON_LOAN
    And the loan is confirmed with the due date

  Scenario: 2a IdP rejects the card
    When the IdP rejects the card of "s1234"
    Then the loan is refused with reason AUTH_FAILED
    And no loan for "C-778" exists

  Scenario: 3a Outstanding fine above the limit
    Given "s1234" is authenticated
    And "s1234" owes a fine of 12.50
    When "s1234" borrows copy "C-778"
    Then the loan is refused with reason FINE_LIMIT
    And copy "C-778" is still AVAILABLE

  Scenario: 5a Copy reserved for another member
    Given "s1234" is authenticated
    And copy "C-778" is reserved for "s9999"
    When "s1234" borrows copy "C-778"
    Then the loan is refused with reason RESERVED
    And no loan for "C-778" exists
