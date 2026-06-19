Feature: Login in mobile application

  @smoke @login
  Scenario: Successful login with valid credentials
    Given the user is on the login page
    When the user logs in with username "testuser" and password "Password123"
    Then the user should be logged in successfully