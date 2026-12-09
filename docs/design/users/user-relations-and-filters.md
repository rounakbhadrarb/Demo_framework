# User Relations and Filters

Owner: Customer support tooling · Status: Approved

## Why this exists
Support agents need to see everything that belongs to a customer from one screen. The user
directory therefore exposes nested collections and generic filters.

## Nested collections

| Call | Returns | Reference data (user 1, Emily Johnson) |
|------|---------|-----------------------------------------|
| `GET /users/{id}/carts` | `{ "carts": [...], "total": n }` | 1 cart (cart id 1) |
| `GET /users/{id}/posts` | `{ "posts": [...], "total": n }` | 1 post |
| `GET /users/{id}/todos` | `{ "todos": [...], "total": n }` | 2 todos |

`GET /users/{id}/carts` is equivalent to `GET /carts/user/{id}`.

## Filtering
`GET /users/filter?key=<dotted.path>&value=<value>` compares one field, nested paths included.

| Filter | Matches |
|--------|---------|
| `key=role&value=admin` | 5 users: Emily, Michael, Sophia, James, Emma |
| `key=role&value=moderator` | 10 users |
| `key=address.city&value=Phoenix` | 17 users |
| `key=hair.color&value=Brown` | 23 users |

## Sorting and search
* `sortBy` / `order` work as on products: `sortBy=firstName&order=asc` starts with **Aaliyah**
  (id 84); `sortBy=age&order=desc` starts with **James** (id 4, age 46).
* `GET /users/search?q=johnson` returns 2 users.

## Roles
`role` is one of `admin`, `moderator` or `user`. User 1 (`emilys`) is an **admin**.
