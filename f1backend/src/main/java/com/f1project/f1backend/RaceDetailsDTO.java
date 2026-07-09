package com.f1project.f1backend;

import java.util.List;

public record RaceDetailsDTO(
        String round,
        String date,
        String time,
        String raceId,
        String raceName,
        String url,
        List<RaceResultDTO> results
) {}