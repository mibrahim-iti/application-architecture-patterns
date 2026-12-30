package io.github.mibrahimiti.vehicle.adapters.outbound.persistence.mapper;

import io.github.mibrahimiti.vehicle.adapters.outbound.persistence.entity.BodyType;
import io.github.mibrahimiti.vehicle.adapters.outbound.persistence.entity.Chassis;
import io.github.mibrahimiti.vehicle.adapters.outbound.persistence.entity.Make;
import io.github.mibrahimiti.vehicle.adapters.outbound.persistence.entity.VehicleEntity;
import io.github.mibrahimiti.vehicle.domain.model.Vehicle;
import io.github.mibrahimiti.vehicle.domain.model.VehicleMetadata;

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
        io.github.mibrahimiti.vehicle.domain.model.objectvalue.Chassis.of(vehicleEntity.getChassis().value()),
        io.github.mibrahimiti.vehicle.domain.model.objectvalue.Make.of(vehicleEntity.getMake().value()),
        vehicleEntity.getModel(),
        io.github.mibrahimiti.vehicle.domain.model.objectvalue.BodyType.of(vehicleEntity.getBodyType().value()),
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
