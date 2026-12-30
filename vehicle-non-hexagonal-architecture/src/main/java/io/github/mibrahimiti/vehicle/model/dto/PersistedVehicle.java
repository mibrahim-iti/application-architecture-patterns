package io.github.mibrahimiti.vehicle.model.dto;

import io.github.mibrahimiti.vehicle.model.domain.Vehicle;
import io.github.mibrahimiti.vehicle.model.domain.VehicleId;
import io.github.mibrahimiti.vehicle.util.Validate;

public record PersistedVehicle(VehicleId vehicleId, VehicleInfo vehicleInfo) {
  public PersistedVehicle {
    Validate.notNull(vehicleId, "vehicleId");
    Validate.notNull(vehicleInfo, "vehicleDto");
  }

  public static PersistedVehicle from(Vehicle vehicle) {
    return new PersistedVehicle(VehicleId.of(vehicle.getId()), createVehicleDto(vehicle));
  }

  private static VehicleInfo createVehicleDto(Vehicle vehicle) {
    return new VehicleInfo(
        vehicle.isActive(),
        vehicle.getBodyType(),
        vehicle.getChassis(),
        vehicle.getMake(),
        vehicle.getModel()
    );
  }
}
