@carts
Feature: Shopping carts
  As a shopper on ShopEase
  I want my cart to be stored and priced correctly
  So that I am charged the right amount at checkout

  @smoke @positive
  Scenario: Existing cart total is consistent with its lines
    When I request the cart with id "1"
    Then the response status code should be 200
    And the cart total should equal the sum of its product totals

  @positive
  Scenario: Create a cart with two products
    Given a cart with the following products:
      | productId | quantity |
      | 1         | 2        |
      | 5         | 1        |
    When user 1 submits the cart
    Then the response status code should be 201
    And the cart should contain 2 distinct products and 3 items in total
    And the cart total should equal the sum of its product totals

  @negative
  Scenario: Cart without a user is rejected
    Given a cart with the following products:
      | productId | quantity |
      | 1         | 1        |
    When the cart is submitted without a user
    Then the response status code should be 400
    And the response message should be "User id is required"

  @negative
  Scenario: Cart for an unknown user is rejected
    Given a cart with the following products:
      | productId | quantity |
      | 1         | 1        |
    When user 99999 submits the cart
    Then the response status code should be 404
    And the response message should be "User with id '99999' not found"

  @negative
  Scenario: Empty cart is rejected
    Given an empty cart
    When user 1 submits the cart
    Then the response status code should be 400
    And the response message should be "products can not be empty"

  @negative
  Scenario: Unknown cart id returns 404
    When I request the cart with id "9999"
    Then the response status code should be 404
    And the response message should be "Cart with id '9999' not found"
