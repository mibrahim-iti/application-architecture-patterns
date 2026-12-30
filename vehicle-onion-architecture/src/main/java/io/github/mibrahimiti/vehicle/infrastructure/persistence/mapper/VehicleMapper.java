package io.github.mibrahimiti.vehicle.infrastructure.persistence.mapper;

import io.github.mibrahimiti.vehicle.domain.models.Vehicle;
import io.github.mibrahimiti.vehicle.domain.models.VehicleMetadata;
import io.github.mibrahimiti.vehicle.domain.models.objectvalue.BodyType;
import io.github.mibrahimiti.vehicle.domain.models.objectvalue.Chassis;
import io.github.mibrahimiti.vehicle.domain.models.objectvalue.Make;
import io.github.mibrahimiti.vehicle.infrastructure.persistence.entity.VehicleEntity;

public class VehicleMapper {
  private VehicleMapper() {
    throw new IllegalStateException();
  }

  public static Vehicle toVehicle(VehicleEntity vehicleEntity) {
    VehicleMetadata vehicleMetadata = new VehicleMetadata(
        vehicleEntity.getId(),
        vehicleEntity.getCreatedAt(),
        vehicleEntity.getUpdatedAt()
    );

    return Vehicle.reconstitute(
        Chassis.of(vehicleEntity.getChassis().value()),
        Make.of(vehicleEntity.getMake().value()),
        vehicleEntity.getModel(),
        BodyType.of(vehicleEntity.getBodyType().value()),
        vehicleEntity.isActive(),
        vehicleMetadata
    );
  }

  public static VehicleEntity toVehicleEntity(Vehicle vehicle) {
    return new VehicleEntity(
        Chassis.of(vehicle.getChassis().value()),
        Make.of(vehicle.getMake().value()),
        vehicle.getModel(),
        BodyType.of(vehicle.getBodyType().value()),
        vehicle.isActive()
    );
  }
}
