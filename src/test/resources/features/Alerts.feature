# Project: SQE Semester Project
# Students: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)

Feature: Handling Alerts and Popups

  @TestCase2
  Scenario: Validate Alert Box Interaction with Navigation
    Given user navigates to "https://demo.automationtesting.in/Register.html"
    When user hovers over SwitchTo menu and clicks Alerts
    And user clicks the button to display an alert box
    And user switches to alert and accepts it
    Then user should see the message "You pressed Ok"
    And alert test result is logged in Redis
