# Project: SQE Semester Project
# Students: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)

Feature: Broken Image Validation

  @TestCase11
  Scenario: Verify all images on the page are loading correctly
    Given user navigates to "https://demo.automationtesting.in/Register.html"
    When user scans all images on the page
    Then there should be no broken images found
    And broken image test result is logged in Redis
