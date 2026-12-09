@products
Feature: Product catalogue
  As a shopper on ShopEase
  I want to look up and search products
  So that I can find what I want to buy

  @smoke @positive
  Scenario: Fetch a single product by its id
    When I request the product with id "1"
    Then the response status code should be 200
    And the product title should be "Essence Mascara Lash Princess"
    And the product should have a positive price

  @negative
  Scenario Outline: Unknown or malformed product id returns 404
    When I request the product with id "<id>"
    Then the response status code should be 404
    And the response message should be "Product with id '<id>' not found"

    Examples:
      | id    |
      | 99999 |
      | abc   |

  @positive
  Scenario: Search returns only matching products
    When I search products for "phone"
    Then the response status code should be 200
    And every returned product should mention "phone"

  @negative
  Scenario: Search with no match returns an empty list
    When I search products for "zzqqxxnotaproduct"
    Then the response status code should be 200
    And the response field "total" should be 0
    And the response list "products" should contain 0 items

  @positive
  Scenario: Products can be paged with limit and skip
    When I request products with limit 5 and skip 10
    Then the response status code should be 200
    And the response list "products" should contain 5 items
    And the first returned product id should be 11
