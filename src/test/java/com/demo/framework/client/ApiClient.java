package com.demo.framework.client;

import com.demo.framework.config.FrameworkConfig;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

/** Thin REST Assured wrapper — every step definition sends requests through this class. */
public class ApiClient {

    private String bearerToken;

    public void setBearerToken(String token) {
        this.bearerToken = token;
    }

    private RequestSpecification request() {
        int timeout = FrameworkConfig.timeoutMs();
        RequestSpecBuilder builder = new RequestSpecBuilder()
                .setBaseUri(FrameworkConfig.baseUrl())
                .setContentType(ContentType.JSON)
                .setConfig(RestAssuredConfig.config().httpClient(HttpClientConfig.httpClientConfig()
                        .setParam("http.connection.timeout", timeout)
                        .setParam("http.socket.timeout", timeout)));
        if (bearerToken != null) {
            builder.addHeader("Authorization", "Bearer " + bearerToken);
        }
        return RestAssured.given().spec(builder.build());
    }

    public Response get(String path) {
        return request().get(path);
    }

    public Response get(String path, Map<String, ?> queryParams) {
        return request().queryParams(queryParams).get(path);
    }

    public Response post(String path, Object body) {
        return request().body(body).post(path);
    }

    public Response put(String path, Object body) {
        return request().body(body).put(path);
    }

    public Response delete(String path) {
        return request().delete(path);
    }
}
