package ru.qa.automation.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class SuggestAddressResponse {

    private List<AddressSuggestion> suggestions;

    public List<AddressSuggestion> getSuggestions() {
        return suggestions;
    }
}
