@regression
Feature: Shipping cost
  As a shopper
  I want to see the shipping cost for my country
  So that I know the total before I pay

  Scenario Outline: Shipping depends on the country
    Given I'm on the Store Page
    And I have a "Blue Shoes" in the cart
    And I'm on the Checkout page
    When I select the billing country "<country>"
    Then the shipping cost should be <shipping>

    Examples:
      | country             | shipping |
      | United States (US)  | 5.00     |
      | United Kingdom (UK) | 10.00    |