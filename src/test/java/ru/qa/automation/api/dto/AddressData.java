package ru.qa.automation.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class AddressData {

    private String country;
    private String region;
    private String city;

    @JsonProperty("city_with_type")
    private String cityWithType;

    @JsonProperty("region_with_type")
    private String regionWithType;

    @JsonProperty("postal_code")
    private String postalCode;

    public String getCountry() {
        return country;
    }

    public String getRegion() {
        return region;
    }

    public String getCity() {
        return city;
    }

    public String getCityWithType() {
        return cityWithType;
    }

    public String getRegionWithType() {
        return regionWithType;
    }

    public String getPostalCode() {
        return postalCode;
    }
}
