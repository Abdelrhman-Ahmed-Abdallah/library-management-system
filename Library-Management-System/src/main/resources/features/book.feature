Feature: Book Management

  Scenario: Create a new book
    Given the library has no book with id 1
    When I add a book with id 1, title "Clean Code", author "Robert Martin", and category "Programming"
    Then the book should be added successfully
    And the book should be available

  Scenario: Get all books
    Given the library contains books
    When I request all books
    Then all books should be returned

  Scenario: Get a book by id
    Given a book with id 1 exists
    When I request the book with id 1
    Then the book with id 1 should be returned

  Scenario: Get a book that does not exist
    Given no book with id 99 exists
    When I request the book with id 99
    Then no book should be returned

  Scenario: Update a book
    Given a book with id 1 exists
    When I update book 1 with title "Effective Java", author "Joshua Bloch", and category "Programming"
    Then the book information should be updated successfully

  Scenario: Delete an available book
    Given a book with id 1 exists
    And the book is available
    When I delete book 1
    Then the book should be deleted successfully

  Scenario: Prevent deleting a borrowed book
    Given a book with id 1 exists
    And the book is currently borrowed
    When I delete book 1
    Then the book should not be deleted