# Project: SQE Semester Project
# Students: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)

Feature: Video Player Interaction

  @TestCase14
  Scenario: Play YouTube video and navigate to YouTube tab
    Given user navigates to "https://demo.automationtesting.in/Register.html"
    When user navigates to Video -> Youtube
    And user plays the video
    And user clicks on Watch on YouTube button
    Then user should see a new tab opening YouTube
    And user closes the new tab and returns to video page
    And video test result is logged in Redis
