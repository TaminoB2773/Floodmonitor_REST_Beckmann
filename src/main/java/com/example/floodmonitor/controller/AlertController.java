package com.example.floodmonitor.controller;

import com.example.floodmonitor.model.Station;
import com.example.floodmonitor.model.StationStatus;
import com.example.floodmonitor.service.SimulationService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/alerts")
public class AlertController {

    private final SimulationService simulationService;

    public AlertController(SimulationService simulationService) {
        this.simulationService = simulationService;
    }

    @GetMapping(produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<List<Station>> getActiveAlerts(
            @RequestParam(required = false) StationStatus warningLevel,
            @RequestParam(required = false) String name) {

        List<Station> alerts = simulationService.getAllStations().stream()
                .filter(s -> warningLevel == null
                        ? (s.getStas() == StationStatus.WARNING || s.getStas() == StationStatus.CRITICAL)
                        : s.getStas() == warningLevel)
                .filter(s -> name == null || (s.getStationName() != null && s.getStationName().toLowerCase().contains(name.toLowerCase())))
                .collect(Collectors.toList());

        return ResponseEntity.ok(alerts);
    }
}
