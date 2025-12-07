# Project: SQE Semester Project
# Students: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)

Feature: Slider Widget Interaction

  @TestCase8
  Scenario: Move slider to change value and restore
    Given user navigates to "https://demo.automationtesting.in/Register.html"
    When user navigates to Widgets -> Slider
    
    # Move Right
    And user drags the slider to the right
    Then the slider value should increase
    
    # Move Left (New Step)
    And user drags the slider back to the start
    Then the slider value should be zero
    
    And slider test result is logged in Redis
