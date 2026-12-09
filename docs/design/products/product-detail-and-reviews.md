# Product Detail Page — Data Contract

Owner: Catalogue squad · Status: Approved

## Purpose
Describes the extra fields that `GET /products/{id}` returns for the product detail page (PDP),
beyond the main record listed in the Product Catalogue API.

## Commercial fields

| Field | Meaning | Product 1 | Product 2 |
|-------|---------|-----------|-----------|
| `sku` | Stock-keeping unit | `BEA-ESS-ESS-001` | `BEA-GLA-EYE-002` |
| `availabilityStatus` | Derived from stock: `In Stock`, `Low Stock` or `Out of Stock` | `In Stock` | `In Stock` |
| `minimumOrderQuantity` | Smallest quantity a business buyer can order | 48 | 20 |
| `returnPolicy` | Text shown under the price | `No return policy` | `7 days return policy` |
| `warrantyInformation` | Text shown under the price | `1 week warranty` | `1 year warranty` |
| `shippingInformation` | Delivery promise | `Ships in 3-5 business days` | `Ships in 2 weeks` |
| `stock` | Units on hand | 99 | 34 |

Product 2 is **Eyeshadow Palette with Mirror**. Product 1 is **Essence Mascara Lash Princess**, price **9.99**, weight 4, dimensions
`{width: 15.14, height: 13.08, depth: 22.99}`.

## Reviews
`reviews` is an embedded list; each review has `rating` (1–5), `comment`, `date`, `reviewerName`
and `reviewerEmail`. Products 1 and 2 each carry **3** reviews. Reviews are read-only — there is no
endpoint to add one.

## Meta block
`meta` holds `createdAt`, `updatedAt`, `barcode` and `qrCode`. These values change when the data
set is refreshed, so tests must not assert on them.

## Partial updates
Besides `PUT`, the service accepts `PATCH /products/{id}` with the same partial body; both return the
merged record with the unchanged `id`. A non-numeric id on update gives 404
`Product with id 'abc' not found`.
