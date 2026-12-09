# Product Catalogue API

## Purpose
Lets shoppers look up, search and browse the items that ShopEase sells, and lets
merchandisers maintain product data.

## Product record (main fields)
`id` (int), `title`, `description`, `category`, `price` (decimal, > 0),
`discountPercentage`, `rating` (0–5), `stock` (int), `brand`, `tags` (list), `thumbnail`.

## Endpoints

| Operation | Method & path | Success | Notes |
|-----------|---------------|---------|-------|
| Get one product | `GET /products/{id}` | 200 | Unknown **or non-numeric** id → 404 `Product with id '{id}' not found` |
| List / page products | `GET /products?limit=&skip=` | 200 | 194 products in total; ids are sequential, so `skip=10` starts at id 11 |
| Search | `GET /products/search?q=` | 200 | Matches title, description, category and tags. No match → 200 with `total: 0` |
| Category names | `GET /products/category-list` | 200 | Plain JSON array of slugs such as `smartphones`, `laptops`, `groceries` |
| Products in a category | `GET /products/category/{slug}` | 200 | Every item has `category == slug`; `smartphones` contains 16 items. Unknown slug → 200 with an empty list (not 404) |
| Add product | `POST /products/add` | 201 | Echoes the submitted fields plus a new `id` (195) |
| Update product | `PUT /products/{id}` | 200 | Partial body allowed; response shows the merged record. Unknown id → 404 |
| Delete product | `DELETE /products/{id}` | 200 | Response is the product plus `isDeleted: true` and a `deletedOn` timestamp. Unknown id → 404 |

## Business rules worth testing
1. A product returned by id always has a positive price.
2. Category browsing must never leak products from another category.
3. Paging must respect `limit` exactly and offset by `skip`.
4. Updates must only change the fields that were sent; the `id` stays the same.
5. Delete is a soft delete — the response flags the record instead of returning an empty body.
