# Protected Resources

Owner: Identity squad · Status: Approved

## Concept
Every public resource can also be read through the `/auth` prefix, which requires a valid access
token: `GET /auth/products/1`, `GET /auth/carts/1`, `GET /auth/users/2` and so on. The response
body is identical to the public call.

## Token rules

| Request | Result |
|---------|--------|
| `Authorization: Bearer <accessToken>` from `/auth/login` | 200 with the resource (e.g. `/auth/products/1` → **Essence Mascara Lash Princess**) |
| No `Authorization` header | 401 `Access Token is required` |
| Malformed or expired token | 401 `Invalid/Expired Token!` |
| Raw token without the `Bearer ` prefix | accepted (200) — clients should still send the prefix |

## Token lifetime
`POST /auth/login` accepts an optional `expiresInMins` that sets the access-token lifetime. The login response contains `id`,
`username`, `email`, `firstName`, `lastName`, `gender`, `image`, `accessToken` and `refreshToken`.
`GET /auth/me` for `emilys` returns user id 1 with `role: admin`.

## Login failures
An unknown username and a wrong password both answer 400 `Invalid credentials`, so the API never
reveals which usernames exist.
