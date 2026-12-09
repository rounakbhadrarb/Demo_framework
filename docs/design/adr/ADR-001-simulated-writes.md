# ADR-001: Treat every write as simulated

Status: Accepted · Date: 2026-07-14

## Context
The ShopEase demo runs against the public DummyJSON sandbox. Write calls return realistic results
but nothing is persisted, so a record created in one call cannot be read in the next.

## Decision
Tests assert only on the response of the write call itself. Follow-up reads that expect the change
are forbidden. Ids of new records are predictable (one past the last seeded id: product 195,
cart 209, user 209, post 252, comment 341, todo 255) but tests should only check that an id is present.

## Consequences
* No clean-up steps are needed after tests.
* Multi-step business flows (create a cart, then pay for it) cannot be tested end to end.
