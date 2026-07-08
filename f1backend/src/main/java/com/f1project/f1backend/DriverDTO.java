package com.f1project.f1backend;

import com.fasterxml.jackson.annotation.JsonProperty;


public record DriverDTO(
        String driverId,
        String name,
        String surname,
        String nationality,
        String birthday,
        Integer number,
        String shortName,
        String url,
        String teamId
) {}