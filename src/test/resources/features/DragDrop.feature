# Project: SQE Semester Project
# Students: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)

Feature: Drag and Drop Functionality

  @TestCase5
  Scenario: Drag an item and drop it into the target area
    Given user navigates to "https://demo.automationtesting.in/Register.html"
    When user navigates to Interactions -> Drag and Drop -> Static
    And user drags the Selenium logo and drops it into the drop area
    Then the item should be successfully dropped
    And drag and drop test result is logged in Redis
