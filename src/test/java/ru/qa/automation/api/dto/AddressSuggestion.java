package ru.qa.automation.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class AddressSuggestion {

    private String value;

    @JsonProperty("unrestricted_value")
    private String unrestrictedValue;

    private AddressData data;

    public String getValue() {
        return value;
    }

    public String getUnrestrictedValue() {
        return unrestrictedValue;
    }

    public AddressData getData() {
        return data;
    }
}
