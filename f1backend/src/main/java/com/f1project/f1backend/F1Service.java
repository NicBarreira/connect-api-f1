package com.f1project.f1backend;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.net.http.HttpClient;

@Service
public class F1Service {

    private final RestClient restClient;
    private final ObjectMapper objectMapper;

    public F1Service(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;

        // Criamos uma fábrica HTTP nativa do Java configurada para seguir redirecionamentos
        JdkClientHttpRequestFactory factory = new JdkClientHttpRequestFactory(
                HttpClient.newBuilder()
                        .followRedirects(HttpClient.Redirect.ALWAYS)
                        .build()
        );

        // Inicializamos o RestClient usando essa fábrica
        this.restClient = RestClient.builder()
                .requestFactory(factory)
                .baseUrl("https://f1connectapi.vercel.app")
                .build();
    }

    public CircuitResponseDTO getCircuits(){
        try{
            String jsonRaw = restClient.get()
                    .uri("/api/circuits/")
                    .retrieve()
                    .body(String.class);
            return objectMapper.readValue(jsonRaw, CircuitResponseDTO.class);
        } catch(Exception e){
            throw new RuntimeException("Erro ao converter os dados da F1: " + e.getMessage(), e);
        }
    }

    public DriverResponseDTO getDrivers() {
        try {
            // Adicionamos uma barra '/' no final do endpoint, pois o Vercel costuma exigir para evitar o redirect 308
            String jsonRaw = restClient.get()
                    .uri("https://f1api.dev/api/current/drivers")
                    .retrieve()
                    .body(String.class);


            return objectMapper.readValue(jsonRaw, DriverResponseDTO.class);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao converter os dados da F1: " + e.getMessage(), e);
        }
    }

    public StandingsResponseDTO getStandig(){
        try{
            String jsonRaw = restClient.get()
                    .uri("https://f1api.dev/api/current/drivers-championship")
                    .retrieve()
                    .body(String.class);

            return objectMapper.readValue(jsonRaw, StandingsResponseDTO.class);
        } catch (Exception e){
            throw new RuntimeException("Erro ao converter os dados da F1: " + e.getMessage(), e);
        }
    }

    public RaceResponseDTO getResultsRaces(){
        try{
            String jsonRaw = restClient.get()
                    .uri("https://f1api.dev/api/2026/1/race")
                    .retrieve()
                    .body(String.class);

            return objectMapper.readValue(jsonRaw, RaceResponseDTO.class);
        } catch(Exception e){
            throw new RuntimeException("Erro ao converter os dados da F1: " + e.getMessage(), e);
        }
    }

}