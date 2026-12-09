package com.demo.framework.stepdefinitions.carts;

import com.demo.framework.context.TestContext;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

/** Steps for the Carts API (/carts). */
public class CartsStepDef {

    private static final String CART_PRODUCTS = "cartProducts";

    private final TestContext context;

    public CartsStepDef(TestContext context) {
        this.context = context;
    }

    @When("I request the cart with id {string}")
    public void i_request_the_cart_with_id(String id) {
        context.setResponse(context.api().get("/carts/" + id));
    }

    @Given("a cart with the following products:")
    public void a_cart_with_the_following_products(DataTable table) {
        List<Map<String, Object>> products = new ArrayList<>();
        for (Map<String, String> row : table.asMaps()) {
            products.add(Map.of(
                    "id", Integer.parseInt(row.get("productId")),
                    "quantity", Integer.parseInt(row.get("quantity"))));
        }
        context.put(CART_PRODUCTS, products);
    }

    @Given("an empty cart")
    public void an_empty_cart() {
        context.put(CART_PRODUCTS, new ArrayList<>());
    }

    @When("user {int} submits the cart")
    public void user_submits_the_cart(int userId) {
        Map<String, Object> body = new HashMap<>();
        body.put("userId", userId);
        body.put("products", context.get(CART_PRODUCTS));
        context.setResponse(context.api().post("/carts/add", body));
    }

    @When("the cart is submitted without a user")
    public void the_cart_is_submitted_without_a_user() {
        context.setResponse(context.api().post("/carts/add", Map.of("products", context.get(CART_PRODUCTS))));
    }

    @Then("the cart total should equal the sum of its product totals")
    public void the_cart_total_should_equal_the_sum_of_its_product_totals() {
        List<Float> lineTotals = context.response().jsonPath().getList("products.total", Float.class);
        double sum = lineTotals.stream().mapToDouble(Float::doubleValue).sum();
        assertThat(context.response().jsonPath().getDouble("total")).isCloseTo(sum, within(0.05));
    }

    @Then("the cart should contain {int} distinct products and {int} items in total")
    public void the_cart_should_contain_distinct_products_and_items_in_total(int products, int quantity) {
        assertThat(context.response().jsonPath().getInt("totalProducts")).isEqualTo(products);
        assertThat(context.response().jsonPath().getInt("totalQuantity")).isEqualTo(quantity);
    }
}
