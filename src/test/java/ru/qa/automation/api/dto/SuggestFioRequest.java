package ru.qa.automation.api.dto;

public class SuggestFioRequest {

    private final String query;
    private final int count;

    public SuggestFioRequest(String query, int count) {
        this.query = query;
        this.count = count;
    }

    public String getQuery() {
        return query;
    }

    public int getCount() {
        return count;
    }
}
