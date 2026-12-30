package io.github.mibrahimiti.vehicle.application.usecases;

import io.github.mibrahimiti.vehicle.domain.models.Vehicle;
import io.github.mibrahimiti.vehicle.domain.models.VehicleId;
import io.github.mibrahimiti.vehicle.domain.repositories.VehicleRepository;
import io.github.mibrahimiti.vehicle.domain.services.VehicleService;
import io.github.mibrahimiti.vehicle.domain.util.Validate;

public class CreateVehicleUseCase {
  private final VehicleRepository vehicleRepository;
  private final VehicleService vehicleService;

  public CreateVehicleUseCase(VehicleRepository vehicleRepository, VehicleService vehicleService) {
    this.vehicleRepository = vehicleRepository;
    this.vehicleService = vehicleService;
  }

  public VehicleId create(Vehicle vehicle) {
    Validate.notNull(vehicle, "vehicle");
    vehicleService.validate(vehicle);

    return vehicleRepository.save(vehicle);
  }
}
