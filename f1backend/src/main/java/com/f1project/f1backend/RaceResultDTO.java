package com.f1project.f1backend;

public record RaceResultDTO(
        String position,
        Integer point,
        String grid,
        String time,
        String retired,
        DriverDTO driver
) {}
