package com.demo.framework.stepdefinitions.common;

import com.demo.framework.context.TestContext;
import io.cucumber.java.en.Then;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/** Response assertions shared by every module. */
public class CommonStepDef {

    private final TestContext context;

    public CommonStepDef(TestContext context) {
        this.context = context;
    }

    @Then("the response status code should be {int}")
    public void the_response_status_code_should_be(int expected) {
        assertThat(context.response().statusCode())
                .as("HTTP status. Body: %s", context.response().asString())
                .isEqualTo(expected);
    }

    @Then("the response message should be {string}")
    public void the_response_message_should_be(String expected) {
        assertThat(context.response().jsonPath().getString("message")).isEqualTo(expected);
    }

    @Then("the response field {string} should be {string}")
    public void the_response_field_should_be(String path, String expected) {
        assertThat(context.response().jsonPath().getString(path)).isEqualTo(expected);
    }

    @Then("the response field {string} should be {int}")
    public void the_response_field_should_be_number(String path, int expected) {
        assertThat(context.response().jsonPath().getInt(path)).isEqualTo(expected);
    }

    @Then("the response field {string} should not be empty")
    public void the_response_field_should_not_be_empty(String path) {
        assertThat(context.response().jsonPath().getString(path)).isNotBlank();
    }

    @Then("the response list {string} should contain {int} items")
    public void the_response_list_should_contain_items(String path, int expected) {
        List<Object> items = context.response().jsonPath().getList(path);
        assertThat(items).hasSize(expected);
    }
}
