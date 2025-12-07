# Project: SQE Semester Project
# Students: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)

Feature: Handling Multiple Windows

  @TestCase3
  Scenario: Validate switching between browser tabs
    Given user navigates to "https://demo.automationtesting.in/Register.html"
    When user hovers over SwitchTo menu and clicks Windows
    And user clicks the button to open a new tab
    And user switches focus to the new tab
    Then user should see the Selenium homepage
    And user closes the new tab and returns to parent window
    And window test result is logged in Redis
