# Project: SQE Semester Project
# Students: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)

Feature: E-Commerce Product Interaction

  @TestCase15
  Scenario: Search product, add to cart, and verify cart navigation
    Given user navigates to "https://automationexercise.com/products"
    When user searches for product "Tshirt"
    And user adds the first result to the cart
    Then the "Added!" modal should be visible
    
    # NEW STEPS
    When user clicks on View Cart link in the modal
    Then user should be navigated to the Cart page
    And user navigates back to continue shopping
    
    And product test result is logged in Redis
