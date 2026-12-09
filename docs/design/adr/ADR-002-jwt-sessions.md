# ADR-002: JWT access and refresh tokens

Status: Accepted · Date: 2026-07-21

## Context
Customers must reach their own data without sending the password on every call.

## Decision
`/auth/login` issues a short-lived access token and a refresh token. Clients call `/auth/refresh`
before the access token expires. Protected copies of resources live under the `/auth` prefix.

## Alternatives considered
* Server-side sessions with cookies — rejected: the mobile app cannot share cookies easily.
* API keys per customer — rejected: no expiry and hard to revoke.

## Consequences
Every protected call must handle 401 (`Access Token is required` or `Invalid/Expired Token!`) by
refreshing once and retrying.
