# Authentication API

## Purpose
Issues JSON Web Tokens so that customers can reach their own account data.

## Demo account
Username `emilys`, password `emilyspass` (user id 1, Emily Johnson).

## Endpoints

| Operation | Method & path | Success | Failure cases |
|-----------|---------------|---------|---------------|
| Log in | `POST /auth/login` `{username, password, expiresInMins?}` | 200 with `accessToken`, `refreshToken`, `id`, `username`, `email`, `firstName`, `lastName`, `gender`, `image` | Wrong password → 400 `Invalid credentials`; missing field → 400 `Username and password required` |
| Current user | `GET /auth/me` with `Authorization: Bearer <accessToken>` | 200 with the user record | No header → 401 `Access Token is required`; bad token → 401 `Invalid/Expired Token!` |
| Refresh session | `POST /auth/refresh` `{refreshToken, expiresInMins?}` | 200 with a new `accessToken` and `refreshToken` | Body without token → 401 `Refresh token required`; unknown/forged token → 403 `Invalid refresh token` |

## Security rules worth testing
1. A token obtained from login must unlock `/auth/me` for the same username.
2. The refresh call must hand back a usable access token — it should open `/auth/me` again.
3. Error responses must never contain a token.
