# Project: SQE Semester Project
# Students: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)

Feature: Web Table Interaction

  @TestCase12
  Scenario: Edit the first row in the Web Table
    Given user navigates to "https://demo.automationtesting.in/Register.html"
    When user navigates to WebTable page
    And user retrieves the email from the first row
    And user clicks the Edit button on the first row
    Then the row should be in edit mode
    And webtable test result is logged in Redis
