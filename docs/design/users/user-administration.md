# User Administration

Owner: Customer support tooling · Status: Approved

## Scope
Back-office staff can register, correct and close customer accounts. As with every write in
ShopEase, the calls are simulated and nothing is stored.

## Operations

| Operation | Call | Success | Failure cases |
|-----------|------|---------|---------------|
| Register | `POST /users/add` | **201** with the new id **209** and the submitted fields; fields not sent come back empty | none — even an empty body is accepted |
| Correct | `PUT /users/{id}` (partial body) | 200 with the merged record, e.g. user 2 with `lastName: Owais` → Michael Owais | Unknown id → 404 `User with id '999999' not found` |
| Close | `DELETE /users/{id}` | 200 with the user plus `isDeleted: true` and `deletedOn` | Unknown id → 404 `User with id '999999' not found`; non-numeric id → 400 `Invalid user id 'abc'` |

## Validation differences to remember
* Users reject a non-numeric id with **400**, while products and carts answer **404**.
* User 0 does not exist: `GET /users/0` → 404 `User with id '0' not found`.
