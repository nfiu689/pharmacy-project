package com.my.pharmacy_back.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DocumentDto {
    @JsonProperty("id")
    private String placeId;
    @JsonProperty("place_name")
    private String placeName;
    @JsonProperty("address_name")
    private String addressName;
    @JsonProperty("phone")
    private String phone;
    @JsonProperty("x")
    private double longitude;
    @JsonProperty("y")
    private double latitude;
    @JsonProperty("distance")
    private double distance;
}