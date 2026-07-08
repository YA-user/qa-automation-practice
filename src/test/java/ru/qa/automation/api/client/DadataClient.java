package ru.qa.automation.api.client;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import ru.qa.automation.api.dto.IpLocateRequest;
import ru.qa.automation.api.dto.SuggestAddressRequest;

public class DadataClient {

    private static final String BASE_URL = "https://suggestions.dadata.ru";

    private final String token;

    public DadataClient(String token) {
        this.token = token;
    }

    public Response detectAddressByIp(String ip) {
        return RestAssured.given()
                .baseUri(BASE_URL)
                .accept(ContentType.JSON)
                .header("Authorization", "Token " + token)
                .queryParam("ip", ip)
                .when()
                .get("/suggestions/api/4_1/rs/iplocate/address");
    }

    public Response detectAddressByIp(IpLocateRequest request) {
        return RestAssured.given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .header("Authorization", "Token " + token)
                .body(request)
                .when()
                .post("/suggestions/api/4_1/rs/iplocate/address");
    }

    public Response suggestAddress(SuggestAddressRequest request) {
        return RestAssured.given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .header("Authorization", "Token " + token)
                .body(request)
                .when()
                .post("/suggestions/api/4_1/rs/suggest/address");
    }
}
