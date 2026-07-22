package ru.qa.automation.api.specification;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import ru.qa.automation.api.auth.DadataTokenAuthScheme;
import ru.qa.automation.config.TestConfig;

public final class DadataSpecifications {

    private DadataSpecifications() {
    }

    public static RequestSpecification authorized(String token) {
        return baseSpecBuilder()
                .setAuth(new DadataTokenAuthScheme(token))
                .build();
    }

    public static RequestSpecification withoutAuthorization() {
        return baseSpecBuilder().build();
    }

    private static RequestSpecBuilder baseSpecBuilder() {
        return new RequestSpecBuilder()
                .setBaseUri(TestConfig.getRequired("dadata.base.url"))
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .log(LogDetail.METHOD)
                .log(LogDetail.URI)
                .log(LogDetail.BODY);
    }
}
