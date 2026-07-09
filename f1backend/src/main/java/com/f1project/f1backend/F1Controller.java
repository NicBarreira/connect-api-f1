package com.f1project.f1backend;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class F1Controller {

    private final F1Service f1Service;

    public F1Controller(F1Service f1Service) {
        this.f1Service = f1Service;
    }

    @GetMapping("/drivers")
    public DriverResponseDTO getAllDrivers() {
        return f1Service.getDrivers();
    }

    @GetMapping("/circuits")
    public CircuitResponseDTO getAllCircuits(){

        return f1Service.getCircuits();
    }

    @GetMapping("/standing")
    public StandingsResponseDTO getAllStandings(){

        return f1Service.getStandig();
    }

    @GetMapping("/raceresults")
        public RaceResponseDTO getAllRaces(){
            return f1Service.getResultsRaces();
        }
}

