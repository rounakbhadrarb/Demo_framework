# Non-Functional Requirements

Owner: Platform team · Status: Approved

## Performance
* Read calls (`GET`) should answer within 800 ms at the 95th percentile from the test runners.
* Regression tests must not run load: at most 5 parallel requests per test class.

## Availability and resilience
* The public sandbox may briefly rate-limit clients. Tests retry a call once on 429 or 503,
  never on 4xx business errors.
* Automated clients must send a `User-Agent` header; requests without one can be blocked by the CDN.

## Security
* Tokens and passwords must never be written to test logs; mask them in failure messages.
* Only the published demo account (`emilys`) is used by automated tests.

## Data
* Reference data (counts, names, prices) is stable between data-set refreshes, but timestamps in
  `meta` blocks and `deletedOn` fields change on every call and must not be asserted exactly.

## Diagnostics
`GET /test` returns `{"status": "ok", "method": "GET"}` and is used as a health check.
`GET /http/{code}/{message}` returns any status code on demand — useful for testing client
error handling, e.g. `/http/404/Not here` gives 404 with `message: "Not here"`.
