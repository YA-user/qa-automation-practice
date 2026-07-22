package ru.qa.automation.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class SuggestFioResponse {

    private List<FioSuggestion> suggestions;

    public List<FioSuggestion> getSuggestions() {
        return suggestions;
    }
}
