# Skill — products module

- Feature file: `src/test/resources/features/products/products.feature`
- Step class: `com.demo.framework.stepdefinitions.products.ProductsStepDef`
- API: `/products` — see docs/design/products-api.md

## Example step
```java
@When("I request the product with id {string}")
public void i_request_the_product_with_id(String id) {
    context.setResponse(context.api().get("/products/" + id));
}

@Then("every returned product should belong to category {string}")
public void every_returned_product_should_belong_to_category(String category) {
    List<String> categories = context.response().jsonPath().getList("products.category");
    assertThat(categories).isNotEmpty().allMatch(category::equals);
}
```

## Hints
- Update/delete calls need a body map: `context.api().put("/products/" + id, Map.of("price", 12.5))`.
- Writes are simulated: assert on the write response only.
- Query parameters: `context.api().get("/products", Map.of("limit", 5, "skip", 10))`.
