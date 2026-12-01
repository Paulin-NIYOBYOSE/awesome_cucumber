Feature: Add to cart
  As a shopper
  I want to add products from the store
  So that I can buy them later

  @smoke
  Scenario Outline: Add one quantity from the store
    Given I'm on the Store Page
    When I add a "<product_name>" to the cart
    Then I should see 1 "<product_name>" in the cart

    Examples:
      | product_name    |
      | Blue Shoes      |
      | Anchor Bracelet |