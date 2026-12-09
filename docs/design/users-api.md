# User Directory API

## Purpose
Gives support staff a read-only view of registered customers.

## User record (main fields)
`id`, `firstName`, `lastName`, `age`, `gender`, `email`, `username`,
`hair` `{color, type}`, `address` `{city, state, country}`, `company` `{name, title}`, `role`.

## Endpoints

| Operation | Method & path | Success | Failure cases |
|-----------|---------------|---------|---------------|
| Get user | `GET /users/{id}` | 200 | Unknown id → 404 `User with id '{id}' not found`; non-numeric id → 400 `Invalid user id '{id}'` |
| Search users | `GET /users/search?q=` | 200 `{ "users": [...], "total": n }` | No match → 200 with an empty list |
| Filter users | `GET /users/filter?key=<dotted.path>&value=` | 200 | e.g. `key=hair.color&value=Brown` returns 23 users, each with brown hair |
| Page users | `GET /users?limit=&skip=` | 200 | 208 users in total |

## Reference data
- User 2 is **Michael Williams**.
- Searching for `emily` returns 2 users.
