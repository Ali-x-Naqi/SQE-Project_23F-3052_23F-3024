# Project: SQE Semester Project
# Students: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)

Feature: Handling Iframes

  @TestCase4
  Scenario: Interact with elements inside an Iframe
    Given user navigates to "https://demo.automationtesting.in/Register.html"
    When user hovers over SwitchTo menu and clicks Frames
    And user switches focus to the Single Iframe
    And user enters text "Hello Selenium" into the frame text box
    Then user switches back to default content
    And frame test result is logged in Redis
