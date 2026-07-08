package com.f1project.f1backend;

import java.util.List;

public record DriverResponseDTO(
        String api,
        String url,
        Integer limit,
        Integer offset,
        Integer total,
        Integer season,
        String championshipId,
        List<DriverDTO> drivers // Aqui é onde a mágica acontece!
) {}