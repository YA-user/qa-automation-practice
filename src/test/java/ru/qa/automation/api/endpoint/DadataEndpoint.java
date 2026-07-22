package ru.qa.automation.api.endpoint;

public enum DadataEndpoint {

    IP_LOCATE_ADDRESS("/suggestions/api/4_1/rs/iplocate/address"),
    SUGGEST_ADDRESS("/suggestions/api/4_1/rs/suggest/address"),
    SUGGEST_FIO("/suggestions/api/4_1/rs/suggest/fio");

    private final String path;

    DadataEndpoint(String path) {
        this.path = path;
    }

    public String path() {
        return path;
    }
}
