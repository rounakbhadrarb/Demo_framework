package com.demo.framework.stepdefinitions.products;

import com.demo.framework.context.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/** Steps for the Products catalogue API (/products). */
public class ProductsStepDef {

    private final TestContext context;

    public ProductsStepDef(TestContext context) {
        this.context = context;
    }

    @When("I request the product with id {string}")
    public void i_request_the_product_with_id(String id) {
        context.setResponse(context.api().get("/products/" + id));
    }

    @When("I search products for {string}")
    public void i_search_products_for(String query) {
        context.setResponse(context.api().get("/products/search", Map.of("q", query)));
    }

    @When("I request products with limit {int} and skip {int}")
    public void i_request_products_with_limit_and_skip(int limit, int skip) {
        context.setResponse(context.api().get("/products", Map.of("limit", limit, "skip", skip)));
    }

    @Then("the product title should be {string}")
    public void the_product_title_should_be(String title) {
        assertThat(context.response().jsonPath().getString("title")).isEqualTo(title);
    }

    @Then("the product should have a positive price")
    public void the_product_should_have_a_positive_price() {
        assertThat(context.response().jsonPath().getDouble("price")).isPositive();
    }

    @Then("every returned product should mention {string}")
    public void every_returned_product_should_mention(String text) {
        List<Map<String, Object>> products = context.response().jsonPath().getList("products");
        assertThat(products).isNotEmpty();
        String needle = text.toLowerCase();
        for (Map<String, Object> product : products) {
            String haystack = (product.get("title") + " " + product.get("description") + " "
                    + product.get("category") + " " + product.get("tags")).toLowerCase();
            assertThat(haystack).as("product %s", product.get("id")).contains(needle);
        }
    }

    @Then("the first returned product id should be {int}")
    public void the_first_returned_product_id_should_be(int id) {
        assertThat(context.response().jsonPath().getInt("products[0].id")).isEqualTo(id);
    }
}
