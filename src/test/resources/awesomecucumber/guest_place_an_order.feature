@regression
Feature: Place an order
  As a guest customer
  I want to place an order without an account
  So that I can buy quickly

  Background:
    Given I'm a guest customer
    And my billing details are
      | firstname | lastname | address_line1     | city  | state | zip   | email           |
      | demo      | user     | 6300 Spring Creek | Plano | Texas | 75024 | demo@example.com |
    And I have a "Blue Shoes" in the cart
    And I'm on the Checkout page

  @smoke
  Scenario: Place an order using the default payment option
    When I provide billing details
    And I place an order
    Then the order should be placed successfully