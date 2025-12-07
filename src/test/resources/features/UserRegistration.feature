# Project: SQE Semester Project
# Students: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)

Feature: Demo Site Registration

  @TestCase1
  Scenario: Register on Demo Site using Excel Data
    Given user navigates to "https://demo.automationtesting.in/Register.html"
    When user enters personal details from Excel row 3
    And user selects gender and hobbies
    And user selects Skill "Java"
    And user sets DOB to "1995" "February" "15"
    And user enters password from Excel row 3
    And user clicks Submit
    Then registration data is logged in Redis
