# ADR-003: One envelope and offset paging for all collections

Status: Accepted · Date: 2026-08-02

## Decision
All collection endpoints return `{ "<items>": [...], "total": n, "skip": n, "limit": n }` and page
with `limit` / `skip`. Cursor paging was rejected because the catalogue is small (under 300 items per
resource) and the merchandising console needs to jump to arbitrary pages.

## Consequences
Clients compute the number of pages as `ceil(total / limit)`. Generic helpers in the test framework
can read any collection by its item key.
