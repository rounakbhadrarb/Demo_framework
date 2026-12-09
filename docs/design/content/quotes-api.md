# Quotes API

Owner: Marketing · Status: Draft — used for the rotating banner on the home page.

## Record and endpoints
A quote has `id`, `quote` and `author`. Quote 1 is by **Rumi**:
"Your heart is the size of an ocean. Go find yourself in its hidden depths."

| Operation | Call | Success | Failure cases |
|-----------|------|---------|---------------|
| List | `GET /quotes` | 200, `total: 1454` | — |
| Random | `GET /quotes/random` | 200 with `id`, `quote`, `author` | — |
| Get one | `GET /quotes/{id}` | 200 | Unknown id → 404 `Quote with id '9999' not found` |
