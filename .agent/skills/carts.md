# Skill — carts module

- Feature file: `src/test/resources/features/carts/carts.feature`
- Step class: `com.demo.framework.stepdefinitions.carts.CartsStepDef`
- API: `/carts` — see docs/design/carts-api.md

## Example step
```java
@When("I request the cart with id {string}")
public void i_request_the_cart_with_id(String id) {
    context.setResponse(context.api().get("/carts/" + id));
}
```

## Hints
- Build cart lines from a DataTable with columns `productId | quantity`.
- Totals are decimals — compare with `isCloseTo(expected, within(0.05))`.
