package ru.qa.automation.api.tests;

import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import ru.qa.automation.api.dto.AddressSuggestion;
import ru.qa.automation.api.dto.IpLocateResponse;
import ru.qa.automation.api.dto.SuggestAddressRequest;
import ru.qa.automation.api.dto.SuggestAddressResponse;
import ru.qa.automation.api.dto.SuggestFioRequest;
import ru.qa.automation.api.dto.SuggestFioResponse;
import ru.qa.automation.api.service.DadataService;
import ru.qa.automation.api.specification.DadataSpecifications;
import ru.qa.automation.config.TestConfig;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

@Tag("api")
class DadataApiTest {

    private DadataService authorizedService;
    private DadataService serviceWithInvalidToken;
    private DadataService serviceWithoutToken;

    @BeforeEach
    void setUp() {
        authorizedService = new DadataService(DadataSpecifications.authorized(TestConfig.dadataToken()));
        serviceWithInvalidToken = new DadataService(DadataSpecifications.authorized("invalid-token"));
        serviceWithoutToken = new DadataService(DadataSpecifications.withoutAuthorization());
    }

    @Test
    @DisplayName("DaData определяет адрес по IP")
    void shouldDetectAddressByIp() {
        assumeTrue(TestConfig.hasDadataToken(), "Для позитивного теста нужен DADATA_TOKEN");

        Response response = authorizedService.detectAddressByIp(TestConfig.getRequired("dadata.ip"));

        IpLocateResponse body = response.then()
                .statusCode(200)
                .extract()
                .as(IpLocateResponse.class);

        assertThat(body.getLocation())
                .as("DaData должна вернуть объект location для известного российского IP")
                .isNotNull();
        assertThat(body.getLocation().getValue()).isNotBlank();
        assertThat(body.getLocation().getData().getCountry())
                .isEqualTo(TestConfig.getRequired("dadata.expected.country"));
    }

    @Test
    @DisplayName("DaData возвращает подсказки адресов по query")
    void shouldSuggestAddressesByQuery() {
        assumeTrue(TestConfig.hasDadataToken(), "Для позитивного теста нужен DADATA_TOKEN");

        SuggestAddressRequest request = new SuggestAddressRequest(
                TestConfig.getRequired("dadata.address.query"),
                TestConfig.getInt("dadata.address.count")
        );

        Response response = authorizedService.suggestAddress(request);

        SuggestAddressResponse body = response.then()
                .statusCode(200)
                .extract()
                .as(SuggestAddressResponse.class);

        assertThat(body.getSuggestions())
                .as("DaData должна вернуть подсказки по адресу")
                .isNotEmpty();

        AddressSuggestion firstSuggestion = body.getSuggestions().get(0);
        assertThat(firstSuggestion.getValue())
                .containsIgnoringCase(TestConfig.getRequired("dadata.address.query"));
        assertThat(firstSuggestion.getData().getCountry())
                .isEqualTo(TestConfig.getRequired("dadata.expected.country"));
    }

    @Test
    @DisplayName("DaData возвращает подсказки ФИО")
    void shouldSuggestFioByQuery() {
        assumeTrue(TestConfig.hasDadataToken(), "Для позитивного теста нужен DADATA_TOKEN");

        SuggestFioRequest request = new SuggestFioRequest(
                TestConfig.getRequired("dadata.fio.query"),
                TestConfig.getInt("dadata.address.count")
        );

        Response response = authorizedService.suggestFio(request);

        SuggestFioResponse body = response.then()
                .statusCode(200)
                .extract()
                .as(SuggestFioResponse.class);

        assertThat(body.getSuggestions()).isNotEmpty();
        assertThat(body.getSuggestions().get(0).getData().getSurname())
                .isEqualTo(TestConfig.getRequired("dadata.fio.expected.surname"));
    }

    @Test
    @DisplayName("DaData не находит адрес по IP без результата")
    void shouldReturnEmptyLocationForIpWithoutResult() {
        assumeTrue(TestConfig.hasDadataToken(), "Для позитивного теста нужен DADATA_TOKEN");

        Response response = authorizedService.detectAddressByIp(TestConfig.getRequired("dadata.ip.without.result"));

        IpLocateResponse body = response.then()
                .statusCode(200)
                .extract()
                .as(IpLocateResponse.class);

        assertThat(body.getLocation()).isNull();
    }

    @ParameterizedTest(name = "query: \"{0}\"")
    @MethodSource("invalidAddressQueries")
    @DisplayName("DaData возвращает пустой список для некорректного query адреса")
    void shouldReturnNoAddressSuggestionsForInvalidQuery(String query) {
        assumeTrue(TestConfig.hasDadataToken(), "Для позитивного теста нужен DADATA_TOKEN");

        SuggestAddressRequest request = new SuggestAddressRequest(
                query,
                TestConfig.getInt("dadata.address.count")
        );

        Response response = authorizedService.suggestAddress(request);

        SuggestAddressResponse body = response.then()
                .statusCode(200)
                .extract()
                .as(SuggestAddressResponse.class);

        assertThat(body.getSuggestions()).isEmpty();
    }

    @Test
    @DisplayName("DaData отклоняет запрос с невалидным токеном")
    void shouldReturnUnauthorizedForInvalidToken() {
        SuggestAddressRequest request = new SuggestAddressRequest(
                TestConfig.getRequired("dadata.address.query"),
                TestConfig.getInt("dadata.address.count")
        );

        serviceWithInvalidToken.suggestAddress(request)
                .then()
                .statusCode(TestConfig.getInt("dadata.forbidden.status"));
    }

    @Test
    @DisplayName("DaData отклоняет запрос без токена")
    void shouldReturnUnauthorizedWithoutToken() {
        SuggestAddressRequest request = new SuggestAddressRequest(
                TestConfig.getRequired("dadata.address.query"),
                TestConfig.getInt("dadata.address.count")
        );

        int statusCode = serviceWithoutToken.suggestAddress(request)
                .then()
                .extract()
                .statusCode();

        assertThat(statusCode)
                .isIn(TestConfig.getInt("dadata.unauthorized.status"), TestConfig.getInt("dadata.forbidden.status"));
    }

    private static Stream<String> invalidAddressQueries() {
        return Stream.of(
                TestConfig.getRequired("dadata.address.empty.query"),
                TestConfig.getRequired("dadata.address.short.query")
        );
    }
}
