package com.f1project.f1backend;
import java.util.List;


public record CircuitResponseDTO(
        String api,
        String url,
        Integer limit,
        Integer offset,
        Integer total,
        List<CircuitDTO> circuits
){}

