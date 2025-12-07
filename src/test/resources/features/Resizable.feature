# Project: SQE Semester Project
# Students: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)

Feature: Resizable Box Interaction

  @TestCase7
  Scenario: Resize a box to be larger and then smaller
    Given user navigates to "https://demo.automationtesting.in/Register.html"
    When user navigates to Interactions -> Resizable
    And user checks the initial size of the box
    
    # Phase 1: Expand
    And user drags the resize handle to increase size
    Then the box should be larger than before
    
    # Phase 2: Shrink (New)
    And user drags the resize handle to restore original size
    Then the box should be back to original size
    
    And resizable test result is logged in Redis
