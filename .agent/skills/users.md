# Skill — users module

- Feature folder: `src/test/resources/features/users/`
- Package: `com.demo.framework.stepdefinitions.users`
- API: `/users` — see docs/design/users-api.md
- There is no StepDef for this module yet; a new class must inject `TestContext` in its constructor.

## Example step
```java
@When("I request the user with id {string}")
public void i_request_the_user_with_id(String id) {
    context.setResponse(context.api().get("/users/" + id));
}
```
- Filter call: `context.api().get("/users/filter", Map.of("key", "hair.color", "value", "Brown"))`.
