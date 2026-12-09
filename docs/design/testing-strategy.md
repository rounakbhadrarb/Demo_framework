# Testing Strategy

Owner: QA chapter · Status: Approved

## Levels
1. **API regression (this repository)** — Cucumber scenarios per module (products, carts, auth, users)
   running against the sandbox on every pull request.
2. **Contract checks** — the shared envelope and error shape are asserted by common steps.
3. **UI smoke** — owned by the web team, out of scope here.

## What every story should cover
* the happy path of each acceptance criterion;
* at least one negative case using the documented status code **and** message;
* boundary values where the design names them (paging limits, unknown ids, empty lists).

## Tagging
Each scenario carries the story tag (e.g. `@STORY-105`) and a type tag (`@positive` or `@negative`).
Module feature files carry the module tag (`@products`, `@carts`, `@auth`, `@users`).

## Out of scope
Community content (posts, comments, todos, recipes, quotes) is not tested until those features are
approved for release.
