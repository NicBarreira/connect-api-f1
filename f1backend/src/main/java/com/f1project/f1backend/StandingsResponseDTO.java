package com.f1project.f1backend;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonProperty;

public record StandingsResponseDTO(
        String api,
        String url,
        Integer limit,
        Integer offset,
        Integer total,
        Integer season,
        String championshipId,

        @JsonProperty("drivers_championship")
        List<StandingsDTO> standings
) {}
