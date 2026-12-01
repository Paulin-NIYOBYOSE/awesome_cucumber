Feature: Update product quantity
  As a customer
  I want to change product quantity
  So that i can buy many products of the same kind

  @quantity
    Scenario: Update product quantity
      Given I have a "Blue Shoes" in the cart
      When I change the quantity to 2
      Then I should see 2 "Blue Shoes" in the cart
