# Project: SQE Semester Project
# Students: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)

Feature: User Login with Database Credentials

  @DBLogin
  Scenario: Login using credentials fetched from Database
    Given user navigates to "https://automationexercise.com/login"
    When user fetches valid credentials from the database
    And user enters the fetched email and password
    And user clicks the Login button
    Then user should be logged in as "Ali Naqi"
    And login test result is logged in Redis
