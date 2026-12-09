# Shopping Cart API

## Purpose
Stores what a shopper intends to buy and calculates the amounts shown at checkout.

## Cart record
`id`, `userId`, `products` (list of lines), `total`, `discountedTotal`,
`totalProducts` (distinct lines), `totalQuantity` (sum of quantities).

Each line holds `id`, `title`, `price`, `quantity`, `total` (= price × quantity),
`discountPercentage`, `discountedTotal`.

## Endpoints

| Operation | Method & path | Success | Failure cases |
|-----------|---------------|---------|---------------|
| Get cart | `GET /carts/{id}` | 200 | Unknown id → 404 `Cart with id '{id}' not found` |
| Carts of a user | `GET /carts/user/{userId}` | 200 | Returns `{ "carts": [...], "total": n }`; every cart has `userId == userId` (user 33 has one cart). Unknown user → 404 `User with id '{userId}' not found` |
| Create cart | `POST /carts/add` | 201 | No `userId` → 400 `User id is required`; unknown user → 404 `User with id '{id}' not found`; empty `products` → 400 `products can not be empty` |
| Update cart | `PUT /carts/{id}` | 200 | Body `{ "merge": true, "products": [...] }` adds lines to the existing ones (cart 1 has 4 lines, so merging one new product gives `totalProducts: 5`) |
| Delete cart | `DELETE /carts/{id}` | 200 | Response carries `isDeleted: true` and a `deletedOn` timestamp. Unknown id → 404 `Cart with id '{id}' not found` |

## Pricing invariants
- `total` equals the sum of every line `total` (allow a few cents for rounding).
- `totalProducts` equals the number of lines; `totalQuantity` equals the sum of the line quantities.
- Example: user 1 adding product 1 ×2 and product 5 ×1 gives 2 lines, quantity 3, total 28.97.
