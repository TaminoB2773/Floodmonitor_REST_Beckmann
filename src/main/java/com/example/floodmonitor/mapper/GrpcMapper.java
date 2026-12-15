package com.example.floodmonitor.mapper;

import com.example.floodmonitor.grpc.v1.Location;
import com.example.floodmonitor.grpc.v1.Measurement;
import com.example.floodmonitor.grpc.v1.Station;
import com.example.floodmonitor.grpc.v1.StationStatus;
import com.example.floodmonitor.grpc.v1.WarningLevel;
import com.google.protobuf.Timestamp;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class GrpcMapper {

    // --- Timestamp <-> Instant ---

    public Timestamp toProtoTimestamp(Instant instant) {
        if (instant == null) {
            return Timestamp.getDefaultInstance();
        }
        return Timestamp.newBuilder()
                .setSeconds(instant.getEpochSecond())
                .setNanos(instant.getNano())
                .build();
    }

    public Instant toDomainInstant(Timestamp timestamp) {
        if (timestamp == null || (timestamp.getSeconds() == 0 && timestamp.getNanos() == 0)) {
            return null;
        }
        return Instant.ofEpochSecond(timestamp.getSeconds(), timestamp.getNanos());
    }

    // --- Enums: Domain <-> Proto ---

    public WarningLevel toProtoWarningLevel(com.example.floodmonitor.model.WarningLevel level) {
        if (level == null) {
            return WarningLevel.WARNING_LEVEL_UNSPECIFIED;
        }
        return switch (level) {
            case NORMAL -> WarningLevel.WARNING_LEVEL_NORMAL;
            case WARNING -> WarningLevel.WARNING_LEVEL_WARNING;
            case CRITICAL -> WarningLevel.WARNING_LEVEL_CRITICAL;
            case UNKNOWN -> WarningLevel.WARNING_LEVEL_UNKNOWN;
        };
    }

    public com.example.floodmonitor.model.WarningLevel toDomainWarningLevel(WarningLevel protoLevel) {
        if (protoLevel == null) {
            return null;
        }
        return switch (protoLevel) {
            case WARNING_LEVEL_NORMAL -> com.example.floodmonitor.model.WarningLevel.NORMAL;
            case WARNING_LEVEL_WARNING -> com.example.floodmonitor.model.WarningLevel.WARNING;
            case WARNING_LEVEL_CRITICAL -> com.example.floodmonitor.model.WarningLevel.CRITICAL;
            case WARNING_LEVEL_UNKNOWN -> com.example.floodmonitor.model.WarningLevel.UNKNOWN;
            case WARNING_LEVEL_UNSPECIFIED, UNRECOGNIZED -> null;
        };
    }

    public StationStatus toProtoStationStatus(com.example.floodmonitor.model.StationStatus status) {
        if (status == null) {
            return StationStatus.STATION_STATUS_UNSPECIFIED;
        }
        return switch (status) {
            case ONLINE -> StationStatus.STATION_STATUS_ONLINE;
            case MAINTENANCE -> StationStatus.STATION_STATUS_MAINTENANCE;
            case OFFLINE -> StationStatus.STATION_STATUS_OFFLINE;
        };
    }

    public com.example.floodmonitor.model.StationStatus toDomainStationStatus(StationStatus protoStatus) {
        if (protoStatus == null) {
            return null;
        }
        return switch (protoStatus) {
            case STATION_STATUS_ONLINE -> com.example.floodmonitor.model.StationStatus.ONLINE;
            case STATION_STATUS_MAINTENANCE -> com.example.floodmonitor.model.StationStatus.MAINTENANCE;
            case STATION_STATUS_OFFLINE -> com.example.floodmonitor.model.StationStatus.OFFLINE;
            case STATION_STATUS_UNSPECIFIED, UNRECOGNIZED -> null;
        };
    }

    // --- Location & Station ---

    public Location toProtoLocation(com.example.floodmonitor.model.Location domainLocation) {
        if (domainLocation == null) {
            return Location.getDefaultInstance();
        }
        return Location.newBuilder()
                .setLatitude(domainLocation.getLatitude())
                .setLongitude(domainLocation.getLongitude())
                .build();
    }

    public Station toProtoStation(com.example.floodmonitor.model.Station domainStation) {
        return Station.newBuilder()
                .setId(domainStation.getId())
                .setName(domainStation.getName())
                .setRiver(domainStation.getRiver())
                .setLocation(toProtoLocation(domainStation.getLocation()))
                .setNormalWaterLevel(domainStation.getNormalWaterLevel())
                .setWarningWaterLevel(domainStation.getWarningWaterLevel())
                .setCriticalWaterLevel(domainStation.getCriticalWaterLevel())
                .setIsActive(domainStation.isActive())
                .build();
    }

    // --- Measurement ---

    public Measurement toProtoMeasurement(com.example.floodmonitor.model.Measurement domainMeasurement) {
        return Measurement.newBuilder()
                .setStationId(domainMeasurement.getStationId())
                .setTimestamp(toProtoTimestamp(domainMeasurement.getTimestamp()))
                .setWaterLevel(domainMeasurement.getWaterLevel())
                .setFlowRate(domainMeasurement.getFlowRate())
                .setRainfall(domainMeasurement.getRainfall())
                .setTemperature(domainMeasurement.getTemperature())
                .setBatteryLevel(domainMeasurement.getBatteryLevel())
                .setStatus(toProtoStationStatus(domainMeasurement.getStatus()))
                .setWarningLevel(toProtoWarningLevel(domainMeasurement.getWarningLevel()))
                .build();
    }
}
