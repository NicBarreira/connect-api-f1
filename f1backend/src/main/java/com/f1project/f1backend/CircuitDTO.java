package com.f1project.f1backend;
import com.fasterxml.jackson.annotation.JsonProperty;

public record CircuitDTO(
        String id,
        String name,
        String country,
        String city,
        @JsonProperty("official_name") String officialName
){}
