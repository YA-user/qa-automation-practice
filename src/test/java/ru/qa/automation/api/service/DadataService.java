package ru.qa.automation.api.service;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import ru.qa.automation.api.dto.IpLocateRequest;
import ru.qa.automation.api.dto.SuggestAddressRequest;
import ru.qa.automation.api.dto.SuggestFioRequest;
import ru.qa.automation.api.endpoint.DadataEndpoint;

public class DadataService {

    private final RequestSpecification requestSpecification;

    public DadataService(RequestSpecification requestSpecification) {
        this.requestSpecification = requestSpecification;
    }

    public Response detectAddressByIp(String ip) {
        return RestAssured.given(requestSpecification)
                .queryParam("ip", ip)
                .when()
                .get(DadataEndpoint.IP_LOCATE_ADDRESS.path());
    }

    public Response detectAddressByIp(IpLocateRequest request) {
        return RestAssured.given(requestSpecification)
                .body(request)
                .when()
                .post(DadataEndpoint.IP_LOCATE_ADDRESS.path());
    }

    public Response suggestAddress(SuggestAddressRequest request) {
        return RestAssured.given(requestSpecification)
                .body(request)
                .when()
                .post(DadataEndpoint.SUGGEST_ADDRESS.path());
    }

    public Response suggestFio(SuggestFioRequest request) {
        return RestAssured.given(requestSpecification)
                .body(request)
                .when()
                .post(DadataEndpoint.SUGGEST_FIO.path());
    }
}
