# Catalogue Query Options

Owner: Catalogue squad · Status: Approved · Applies to every `GET /products...` collection call.

## Background
The storefront, the merchandising console and the mobile app all page through the catalogue.
Instead of a separate endpoint per screen, the catalogue exposes a small set of query options
that work on the list, search and category endpoints alike.

## Sorting

| Parameter | Values | Default | Effect |
|-----------|--------|---------|--------|
| `sortBy` | any product field, e.g. `price`, `rating`, `title` | none (id order) | Sorts the result before paging |
| `order` | `asc` or `desc` | `asc` | Direction of the sort |

* An unknown `sortBy` field is ignored: the list keeps its natural id order (1, 2, 3, ...).
* Any other `order` value is rejected with **400** and the message
  `Invalid 'order' - should be either 'asc' or 'desc'`.
* Reference data: `sortBy=price&order=asc` starts with product 31 **Lemon** at **0.79**;
  `sortBy=price&order=desc` starts with product 170 **Durango SXT RWD** at **36999.99**;
  `sortBy=rating&order=desc` starts with product 99 **Amazon Echo Plus** (rating 4.99).

## Field selection
`select=title,price` trims every returned item to the listed fields **plus `id`**, which is always
kept so that clients can still link to the product. The envelope (`total`, `skip`, `limit`) is not
affected by `select`.

## Paging rules
* `limit` defaults to 30. `limit=0` means "no limit": all **194** products are returned and the
  envelope reports `limit: 194`.
* When `skip` + `limit` passes the end, only the remaining items are returned and `limit` reports the
  number actually returned (e.g. `limit=5&skip=190` returns ids 191–194 with `limit: 4`).
* `total` always reports the size of the whole result, not of the page.

## Search and category counts
`GET /products/search?q=phone` finds 23 products and `q=laptop` finds 5; the `laptops` category also
contains 5 products. `GET /products/categories` returns 24 objects with `slug`, `name` and `url`,
while `GET /products/category-list` returns the same 24 slugs as plain strings.
