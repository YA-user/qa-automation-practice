package ru.qa.automation.api.tests;

import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import ru.qa.automation.api.client.DadataClient;
import ru.qa.automation.api.dto.AddressSuggestion;
import ru.qa.automation.api.dto.IpLocateResponse;
import ru.qa.automation.api.dto.SuggestAddressRequest;
import ru.qa.automation.api.dto.SuggestAddressResponse;
import ru.qa.automation.config.TestConfig;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

@Tag("api")
class DadataApiTest {

    private DadataClient client;

    @BeforeEach
    void setUp() {
        client = new DadataClient(TestConfig.dadataToken());
    }

    @Test
    void shouldDetectAddressByIp() {
        assumeTrue(TestConfig.hasDadataToken(), "Для позитивного теста нужен DADATA_TOKEN");

        Response response = client.detectAddressByIp(TestConfig.get("dadata.ip"));

        IpLocateResponse body = response.then()
                .statusCode(200)
                .extract()
                .as(IpLocateResponse.class);

        assertThat(body.getLocation())
                .as("DaData должна вернуть объект location для известного российского IP")
                .isNotNull();
        assertThat(body.getLocation().getValue()).isNotBlank();
        assertThat(body.getLocation().getData().getCountry()).isEqualTo("Россия");
    }

    @Test
    void shouldSuggestAddressesByQuery() {
        assumeTrue(TestConfig.hasDadataToken(), "Для позитивного теста нужен DADATA_TOKEN");

        SuggestAddressRequest request = new SuggestAddressRequest(
                TestConfig.get("dadata.address.query"),
                TestConfig.getInt("dadata.address.count")
        );

        Response response = client.suggestAddress(request);

        SuggestAddressResponse body = response.then()
                .statusCode(200)
                .extract()
                .as(SuggestAddressResponse.class);

        assertThat(body.getSuggestions())
                .as("DaData должна вернуть подсказки по адресу")
                .isNotEmpty();

        AddressSuggestion firstSuggestion = body.getSuggestions().get(0);
        assertThat(firstSuggestion.getValue()).containsIgnoringCase("Краснодар");
        assertThat(firstSuggestion.getData().getCountry()).isEqualTo("Россия");
    }

    @Test
    void shouldReturnUnauthorizedForInvalidToken() {
        DadataClient invalidClient = new DadataClient("invalid-token");

        invalidClient.suggestAddress(new SuggestAddressRequest("Краснодар", 1))
                .then()
                .statusCode(403);
    }
}
