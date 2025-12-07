# Project: SQE Semester Project
# Students: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)

Feature: File Upload Functionality

  @TestCase10
  Scenario: Upload a file using the File Upload page
    Given user navigates to "https://demo.automationtesting.in/Register.html"
    When user navigates to More -> File Upload
    And user uploads the file "sample.txt"
    Then the file should be successfully uploaded
    And upload test result is logged in Redis
