package io.github.mibrahimiti.vehicle.mapper;

import java.util.List;

import io.github.mibrahimiti.vehicle.model.api.response.PersistedVehicleResponse;
import io.github.mibrahimiti.vehicle.model.api.response.VehicleInfoResponse;
import io.github.mibrahimiti.vehicle.model.dto.PersistedVehicle;
import io.github.mibrahimiti.vehicle.model.dto.VehicleInfo;

public class ResponseMapper {
  private ResponseMapper() {
    throw new IllegalStateException();
  }

  public static VehicleInfoResponse toVehicleResponse(VehicleInfo vehicleInfo) {
    return new VehicleInfoResponse(vehicleInfo.active(), vehicleInfo.bodyType().value(), vehicleInfo.chassis().value(), vehicleInfo.make().value(),
        vehicleInfo.model().toString());
  }

  public static List<PersistedVehicleResponse> toVehiclesWithIdResponse(List<PersistedVehicle> vehiclesData) {
    return vehiclesData.stream().map(ResponseMapper::toVehicleWithIdResponse).toList();
  }

  private static PersistedVehicleResponse toVehicleWithIdResponse(PersistedVehicle persistedVehicle) {
    VehicleInfo vehicleInfo = persistedVehicle.vehicleInfo();

    return new PersistedVehicleResponse(vehicleInfo.active(), vehicleInfo.bodyType().value(), vehicleInfo.chassis().value(),
        persistedVehicle.vehicleId().value().toString(), vehicleInfo.make().value(), vehicleInfo.model().toString());
  }
}
