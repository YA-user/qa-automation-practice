package ru.qa.automation.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class IpLocateResponse {

    private AddressSuggestion location;

    public AddressSuggestion getLocation() {
        return location;
    }
}
