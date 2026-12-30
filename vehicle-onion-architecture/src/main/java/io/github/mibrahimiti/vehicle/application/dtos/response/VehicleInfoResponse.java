package io.github.mibrahimiti.vehicle.application.dtos.response;

public record VehicleInfoResponse(Boolean active, String bodyType, String chassis, String make, int model) {
}
