Feature: Add/Remove Elements Functionality
  As a user, I want to add and remove elements on the page.

  Scenario: Adding and removing elements successfully
    Given the user is on the add-remove elements page
    Then there should be 0 delete buttons displayed
    When the user clicks the add element button 3 times
    Then there should be 3 delete buttons displayed
    When the user clicks the first delete button
    Then there should be 2 delete buttons displayed
