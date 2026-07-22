package ru.qa.automation.api.auth;

import io.restassured.authentication.AuthenticationScheme;
import io.restassured.internal.http.HTTPBuilder;

import java.util.LinkedHashMap;
import java.util.Map;

public class DadataTokenAuthScheme implements AuthenticationScheme {

    private final String token;

    public DadataTokenAuthScheme(String token) {
        this.token = token;
    }

    @Override
    public void authenticate(HTTPBuilder httpBuilder) {
        Map<Object, Object> headers = new LinkedHashMap<>(httpBuilder.getHeaders());
        headers.put("Authorization", "Token " + token);
        httpBuilder.setHeaders(headers);
    }
}
