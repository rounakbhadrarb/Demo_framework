# Cart Lifecycle

Owner: Checkout squad · Status: Approved

## Overview
A cart is created when the shopper adds the first item and is updated as lines are added or
replaced. Because writes are simulated, every rule below is checked on the response of the call
that performs the change.

## Creating a cart — `POST /carts/add`
Body: `{ "userId": <int>, "products": [ { "id": <productId>, "quantity": <int> } ] }`

| Rule | Result |
|------|--------|
| Valid request | **201**; the new cart has id **209** (one more than the 208 existing carts) |
| `userId` missing | 400 `User id is required` |
| `products` empty | 400 `products can not be empty` |
| User does not exist (e.g. 999999) | 404 `User with id '999999' not found` |
| A product id does not exist | That line is silently dropped; the cart is still created with 201 |

Worked example: user 1 with product 1 × 2 and product 99999 × 1 gives `totalProducts: 1`,
`totalQuantity: 2` and `total: 19.98` (the unknown product is ignored).

## Updating a cart — `PUT /carts/{id}`
* `"merge": true` keeps the existing lines and adds the new ones. Cart 1 has 4 lines and a total
  quantity of 12; merging product 1 × 1 gives `totalProducts: 5`, `totalQuantity: 13`.
* `"merge": false` (or no `merge`) **replaces** all lines: cart 1 updated with product 1 × 1 gives
  `totalProducts: 1` and `totalQuantity: 1`.
* Unknown cart id → 404 `Cart with id '9999' not found`.

## Collections
`GET /carts` reports `total: 208`. `GET /carts/{id}` with a non-numeric id returns 404
`Cart with id 'abc' not found` (not 400, unlike users).
