package io.github.mibrahimiti.vehicle.model.dto;

import java.time.Year;

import io.github.mibrahimiti.vehicle.model.domain.Vehicle;
import io.github.mibrahimiti.vehicle.model.domain.VehicleBuilder;
import io.github.mibrahimiti.vehicle.model.domain.objectvalue.BodyType;
import io.github.mibrahimiti.vehicle.model.domain.objectvalue.Chassis;
import io.github.mibrahimiti.vehicle.model.domain.objectvalue.Make;
import io.github.mibrahimiti.vehicle.util.Validate;

public record VehicleInfo(boolean active, BodyType bodyType, Chassis chassis, Make make, Year model) {
  public VehicleInfo {
    Validate.notNull(bodyType, "bodyType");
    Validate.notNull(chassis, "chassis");
    Validate.notNull(make, "make");
    Validate.notNull(model, "model");
  }

  public Vehicle toVehicle() {
    return VehicleBuilder.builder()
        .chassis(chassis)
        .make(make)
        .model(model)
        .bodyType(bodyType)
        .active(active)
        .build();
  }
}
