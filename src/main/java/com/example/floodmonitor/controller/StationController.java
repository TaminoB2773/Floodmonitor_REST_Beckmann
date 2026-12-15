package com.example.floodmonitor.controller;

import com.example.floodmonitor.exception.ResourceNotFoundException;
import com.example.floodmonitor.model.Station;
import com.example.floodmonitor.model.StationStatus;
import com.example.floodmonitor.service.SimulationService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(
        value = "/api/v1/stations",
        produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE}
)
public class StationController {

    private final SimulationService simulationService;

    public StationController(SimulationService simulationService) {
        this.simulationService = simulationService;
    }


    @GetMapping
    public ResponseEntity<List<Station>> getStations(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) StationStatus warningLevel) {

        List<Station> result = simulationService.getAllStations().stream()
                .filter(s -> name == null || (s.getStationName() != null && s.getStationName().toLowerCase().contains(name.toLowerCase())))
                .filter(s -> warningLevel == null || s.getStas() == warningLevel)
                .collect(Collectors.toList());

        return ResponseEntity.ok(result);
    }


    @GetMapping("/{stationId}")
    public ResponseEntity<Station> getStationById(@PathVariable String stationId) {
        Station station = simulationService.getStationById(stationId)
                .orElseThrow(() -> new ResourceNotFoundException("Station mit der ID " + stationId + " wurde nicht gefunden"));

        return ResponseEntity.ok(station);
    }


    @GetMapping("/{stationId}/measurements/latest")
    public ResponseEntity<Station> getLatestMeasurement(@PathVariable String stationId) {
        Station station = simulationService.getStationById(stationId)
                .orElseThrow(() -> new ResourceNotFoundException("Station mit der ID " + stationId + " wurde nicht gefunden"));

        return ResponseEntity.ok(station);
    }
}
