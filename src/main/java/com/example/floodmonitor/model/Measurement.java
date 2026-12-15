package com.example.floodmonitor.model;

import java.time.Instant;

public class Measurement {
    private String stationId;
    private Instant timestamp;
    private double waterLevel;   // cm
    private double flowRate;     // m³/s
    private double rainfall;     // mm/h
    private double temperature;  // °C
    private double batteryLevel; // %
    private StationStatus status;
    private WarningLevel warningLevel;

    public Measurement() {}

    public Measurement(String stationId, Instant timestamp, double waterLevel,
                       double flowRate, double rainfall, double temperature,
                       double batteryLevel, StationStatus status, WarningLevel warningLevel) {
        this.stationId = stationId;
        this.timestamp = timestamp;
        this.waterLevel = Math.max(0.0, waterLevel);
        this.flowRate = Math.max(0.0, flowRate);
        this.rainfall = Math.max(0.0, rainfall);
        this.temperature = temperature;
        this.batteryLevel = Math.min(100.0, Math.max(0.0, batteryLevel));
        this.status = status;
        this.warningLevel = warningLevel;
    }

    public String getStationId() { return stationId; }
    public void setStationId(String stationId) { this.stationId = stationId; }

    public Instant getTimestamp() { return timestamp; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }

    public double getWaterLevel() { return waterLevel; }
    public void setWaterLevel(double waterLevel) { this.waterLevel = Math.max(0.0, waterLevel); }

    public double getFlowRate() { return flowRate; }
    public void setFlowRate(double flowRate) { this.flowRate = Math.max(0.0, flowRate); }

    public double getRainfall() { return rainfall; }
    public void setRainfall(double rainfall) { this.rainfall = Math.max(0.0, rainfall); }

    public double getTemperature() { return temperature; }
    public void setTemperature(double temperature) { this.temperature = temperature; }

    public double getBatteryLevel() { return batteryLevel; }
    public void setBatteryLevel(double batteryLevel) { this.batteryLevel = Math.min(100.0, Math.max(0.0, batteryLevel)); }

    public StationStatus getStatus() { return status; }
    public void setStatus(StationStatus status) { this.status = status; }

    public WarningLevel getWarningLevel() { return warningLevel; }
    public void setWarningLevel(WarningLevel warningLevel) { this.warningLevel = warningLevel; }
}
