# Project: SQE Semester Project
# Students: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)

Feature: UI Validation

  @TestCase13
  Scenario: Verify Page Title and URL
    Given user navigates to "https://demo.automationtesting.in/Register.html"
    Then the page title should be "Register"
    And the page URL should contain "Register.html"
    And ui validation test result is logged in Redis
