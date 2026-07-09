package com.f1project.f1backend;

import com.fasterxml.jackson.annotation.JsonProperty;

public record RaceResponseDTO(
        String api,
        String url,
        Integer limit,
        Integer offset,
        Integer total,
        Integer season,

        @JsonProperty("races")
        RaceDetailsDTO raceDetails
) {}