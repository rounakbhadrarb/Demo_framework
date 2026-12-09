# Skill — auth module

- Feature file: `src/test/resources/features/auth/auth.feature`
- Step class: `com.demo.framework.stepdefinitions.auth.AuthStepDef`
- API: `/auth` — see docs/design/auth-api.md
- Demo account: `emilys` / `emilyspass`

## Existing building blocks
- `I am logged in as {string} with password {string}` logs in and stores
  `accessToken` and `refreshToken` in the context, and sets the bearer token on the client.
- `I request my profile` calls `GET /auth/me`.

## Example step
```java
@When("I refresh the session")
public void i_refresh_the_session() {
    Map<String, Object> body = new HashMap<>();   // Map.of rejects null values
    String refreshToken = context.get("refreshToken");
    if (refreshToken != null) {
        body.put("refreshToken", refreshToken);
    }
    context.setResponse(context.api().post("/auth/refresh", body));
}
```
- To send a request without a refresh token, leave it out of the body (the API answers 401).
- To reuse a new access token: `context.api().setBearerToken(newToken)`.
