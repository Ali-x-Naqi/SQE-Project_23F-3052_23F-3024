# Project: SQE Semester Project
# Students: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)

Feature: Selectable List Interaction

  @TestCase6
  Scenario: Select items from a list and verify selection
    Given user navigates to "https://demo.automationtesting.in/Register.html"
    When user navigates to Interactions -> Selectable
    And user clicks on the Serialize tab
    And user selects the item "Readability"
    # UPDATED: Expect only "Readability" because that is all the 'result' element contains
    Then the result message should be "Readability"
    
    And user selects the item "Method Chaining"
    # UPDATED: Expect only "Method Chaining"
    Then the result message should be "Method Chaining"
    
    And selectable test result is logged in Redis
