# ShopEase Backend — Design Overview

ShopEase is a fictional online store used to demonstrate the Automated Test Agent.
Its backend is represented by the public **DummyJSON** service (`https://dummyjson.com`),
which offers realistic e-commerce resources without needing an account.

| Area | Base path | Design doc |
|------|-----------|------------|
| Product catalogue | `/products` | [products-api.md](products-api.md) |
| Shopping carts | `/carts` | [carts-api.md](carts-api.md) |
| Authentication | `/auth` | [auth-api.md](auth-api.md) |
| User directory | `/users` | [users-api.md](users-api.md) |

## Cross-cutting conventions

- All payloads are JSON. Requests that change data must send `Content-Type: application/json`.
- Errors are returned as a JSON object with a single `message` field, e.g. `{"message": "..."}`.
- **Write operations are simulated.** POST/PUT/DELETE calls return what the server *would* store,
  but nothing is persisted. A test must therefore assert on the response of the write call itself
  and must never read the record back expecting the change.
- Collection endpoints share one envelope: `{ "<items>": [...], "total": n, "skip": n, "limit": n }`.
  `limit` and `skip` query parameters page through the result; `select` trims the returned fields.
- An empty search or filter result is **not** an error: the service answers `200` with an empty list.

## Status-code policy

| Situation | Status |
|-----------|--------|
| Successful read / update / delete | 200 |
| Successful creation | 201 |
| Malformed input or missing mandatory field | 400 |
| Missing or invalid access token | 401 |
| Refresh token rejected | 403 |
| Referenced record does not exist | 404 |
