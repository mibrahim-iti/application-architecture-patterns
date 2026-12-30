package io.github.mibrahimiti.vehicle.domain.model;

import java.time.LocalDateTime;

public record VehicleMetadata(String id, LocalDateTime createdAt, LocalDateTime updatedAt) {
}
