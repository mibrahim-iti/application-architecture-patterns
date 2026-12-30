package io.github.mibrahimiti.vehicle.mapper;

import java.time.Year;

import io.github.mibrahimiti.vehicle.model.api.request.CreateVehicleRequest;
import io.github.mibrahimiti.vehicle.model.api.request.UpdateVehicleRequest;
import io.github.mibrahimiti.vehicle.model.domain.objectvalue.BodyType;
import io.github.mibrahimiti.vehicle.model.domain.objectvalue.Chassis;
import io.github.mibrahimiti.vehicle.model.domain.objectvalue.Make;
import io.github.mibrahimiti.vehicle.model.dto.VehicleInfo;

public class RequestMapper {
  private RequestMapper() {
    throw new IllegalStateException();
  }

  public static VehicleInfo toVehicleDto(CreateVehicleRequest createVehicleRequest) {
    return new VehicleInfo(
        createVehicleRequest.active(),
        BodyType.of(createVehicleRequest.bodyType()),
        Chassis.of(createVehicleRequest.chassis()),
        Make.of(createVehicleRequest.make()),
        Year.of(createVehicleRequest.model())
    );
  }

  public static VehicleInfo toVehicleDto(UpdateVehicleRequest updateVehicleRequest) {
    return new VehicleInfo(
        updateVehicleRequest.active(),
        BodyType.of(updateVehicleRequest.bodyType()),
        Chassis.of(updateVehicleRequest.chassis()),
        Make.of(updateVehicleRequest.make()),
        Year.of(updateVehicleRequest.model())
    );
  }
}
