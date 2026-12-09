package com.demo.framework.context;

import com.demo.framework.client.ApiClient;
import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

/**
 * Per-scenario state shared between step definition classes.
 * Cucumber's PicoContainer injects one fresh instance into every StepDef constructor.
 */
public class TestContext {

    private final ApiClient api = new ApiClient();
    private final Map<String, Object> values = new HashMap<>();
    private Response response;

    public ApiClient api() {
        return api;
    }

    public Response response() {
        if (response == null) {
            throw new IllegalStateException("No request has been sent in this scenario yet");
        }
        return response;
    }

    public void setResponse(Response response) {
        this.response = response;
    }

    public void put(String key, Object value) {
        values.put(key, value);
    }

    @SuppressWarnings("unchecked")
    public <T> T get(String key) {
        return (T) values.get(key);
    }
}
