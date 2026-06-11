Feature: Login Functionality
  As a user, I want to be able to log in to the secure area.

  Background:
    Given the user is on the login page

  Scenario: Successful login with valid credentials
    When the user enters username "tomsmith" and password "SuperSecretPassword"
    And clicks the login button
    Then the user should see the secure area header "Secure Area"
    And the success flash message should contain "You logged into a secure area!"

  Scenario: Unsuccessful login with invalid credentials
    When the user enters username "invalidUser" and password "invalidPassword"
    And clicks the login button
    Then the error flash message should contain "Your username is invalid!"
