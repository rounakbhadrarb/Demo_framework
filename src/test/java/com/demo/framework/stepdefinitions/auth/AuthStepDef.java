package com.demo.framework.stepdefinitions.auth;

import com.demo.framework.context.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.HashMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/** Steps for the authentication API (/auth). */
public class AuthStepDef {

    private final TestContext context;

    public AuthStepDef(TestContext context) {
        this.context = context;
    }

    @When("I log in with username {string} and password {string}")
    public void i_log_in_with_username_and_password(String username, String password) {
        context.setResponse(context.api().post("/auth/login", Map.of("username", username, "password", password)));
    }

    @When("I log in with username {string} and no password")
    public void i_log_in_with_username_and_no_password(String username) {
        Map<String, Object> body = new HashMap<>();
        body.put("username", username);
        context.setResponse(context.api().post("/auth/login", body));
    }

    @Given("I am logged in as {string} with password {string}")
    public void i_am_logged_in_as_with_password(String username, String password) {
        i_log_in_with_username_and_password(username, password);
        assertThat(context.response().statusCode()).as("login status").isEqualTo(200);
        context.put("accessToken", context.response().jsonPath().getString("accessToken"));
        context.put("refreshToken", context.response().jsonPath().getString("refreshToken"));
        context.api().setBearerToken(context.get("accessToken"));
    }

    @Given("I use the access token {string}")
    public void i_use_the_access_token(String token) {
        context.api().setBearerToken(token);
    }

    @When("I request my profile")
    public void i_request_my_profile() {
        context.setResponse(context.api().get("/auth/me"));
    }

    @Then("the login response should contain an access token and a refresh token")
    public void the_login_response_should_contain_an_access_token_and_a_refresh_token() {
        assertThat(context.response().jsonPath().getString("accessToken")).isNotBlank();
        assertThat(context.response().jsonPath().getString("refreshToken")).isNotBlank();
    }
}
