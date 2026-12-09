# Skill — shared conventions for every module (Demo_framework)

## Stack
Java 17 · Cucumber-JVM 7 (JUnit 5 platform) · REST Assured 5 · AssertJ · PicoContainer.

## Step definition rules
- Use **Cucumber expressions** (`{int}`, `{double}`, `{string}`, `{word}`), not regular expressions.
  Note that `{double}` also matches whole numbers, so never add a `{double}` step next to an
  `{int}` step with the same wording.
- Annotations come from `io.cucumber.java.en.*` (`@Given`, `@When`, `@Then`).
- Each StepDef class receives the shared `TestContext` through its constructor:
  ```java
  private final TestContext context;
  public ProductsStepDef(TestContext context) { this.context = context; }
  ```
- Send requests with `context.api().get/post/put/delete(...)` and store the result with
  `context.setResponse(...)`. Read it back with `context.response()`.
- Keep per-scenario values in `context.put(key, value)` / `context.get(key)`.
- Assert with AssertJ: `assertThat(actual).isEqualTo(expected)`. Never use JUnit `Assert`.
- Method names are snake_case versions of the step text.

## Shared steps (already exist in CommonStepDef — always reuse, never redefine)
- `the response status code should be {int}`
- `the response message should be {string}`
- `the response field {string} should be {string}`
- `the response field {string} should be {double}` (any number: `195`, `29.99`)
- `the response field {string} should be true` / `... should be false`
- `the response field {string} should not be empty`
- `the response list {string} should contain {int} items`

## Gherkin rules
- Tag every scenario with the story id and `@positive` or `@negative`.
- One behaviour per scenario; use `Scenario Outline` when only the data changes.
