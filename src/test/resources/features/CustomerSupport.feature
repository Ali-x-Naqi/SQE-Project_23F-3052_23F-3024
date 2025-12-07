# Project: SQE Semester Project
# Students: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)

Feature: Contact Us Form Submission

  @TestCase16
  Scenario: Fill contact form from Excel and navigate back to Home
    Given user navigates to "https://automationexercise.com"
    When user clicks on Contact Us button
    # This matches the code in ContactUsSteps.java
    And user fills contact form with data from Excel row 3
    And user clicks Submit button
    And user accepts the OK alert
    Then user should see the success message "Success! Your details have been submitted successfully."
    When user clicks the Home button
    Then user should be back on the Home page
    And contact form test result is logged in Redis
