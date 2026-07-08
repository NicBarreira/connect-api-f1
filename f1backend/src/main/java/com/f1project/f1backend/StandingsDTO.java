package com.f1project.f1backend;

import com.fasterxml.jackson.annotation.JsonProperty;


public record StandingsDTO(
        Integer calssificationId,
        String driverId,
        String teamId,
        Integer wins,
        double points,
        Integer position,
        DriverDTO driver


){}