Feature: Complete Purchase Flow

  Scenario: Verify successful login and complete checkout
    Given User navigates to Sauce Demo application
    When User logs in with valid credentials
    Then User should be logged in successfully
    And User should see the products page

    When User adds the two most expensive products to cart
    And User clicks on the cart button
    Then User should be navigated to cart page
    And User should see the products in cart

    When User clicks on checkout button
    Then User should be navigated to checkout page

    When User fills checkout form with following details:
      | firstName | John  |
      | lastName  | Doe   |
      | postalCode| 12345 |
    And User clicks continue button
    Then User should be navigated to checkout overview page
    And User should see the subtotal amount
    And URL should contain "checkout-step-two"

    When User clicks finish button
    Then User should see thank you and dispatch messages
