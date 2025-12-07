# Project: SQE Semester Project
# Students: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)

Feature: Datepicker Interaction

  @TestCase9
  Scenario: Select a specific date from the calendar
    Given user navigates to "https://demo.automationtesting.in/Register.html"
    When user navigates to Widgets -> Datepicker
    And user opens the calendar
    And user selects the day "25" from the calendar
    Then the date field should contain "25"
    And datepicker test result is logged in Redis
