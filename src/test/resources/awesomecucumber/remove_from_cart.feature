@regression
Feature: Remove from cart
  As a shopper
  I want to remove a product from my cart
  So that I only buy what I want

  @cart
  Scenario: Remove the only product from the cart
    Given I have a "Blue Shoes" in the cart
    When I remove "Blue Shoes" from the cart
    Then The cart should be empty