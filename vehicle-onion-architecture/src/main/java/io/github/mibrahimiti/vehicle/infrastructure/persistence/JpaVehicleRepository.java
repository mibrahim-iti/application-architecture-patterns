package io.github.mibrahimiti.vehicle.infrastructure.persistence;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import io.github.mibrahimiti.vehicle.domain.models.Vehicle;
import io.github.mibrahimiti.vehicle.domain.models.VehicleId;
import io.github.mibrahimiti.vehicle.domain.repositories.VehicleRepository;
import io.github.mibrahimiti.vehicle.domain.services.VehicleService;
import io.github.mibrahimiti.vehicle.domain.util.Validate;
import io.github.mibrahimiti.vehicle.infrastructure.persistence.entity.VehicleEntity;

@Component
@Transactional
public class JpaVehicleRepository implements VehicleRepository {
  private final SpringJpaVehicleRepository jpaVehicleRepository;
  private final VehicleService vehicleService;

  public JpaVehicleRepository(SpringJpaVehicleRepository jpaVehicleRepository, VehicleService vehicleService) {
    this.jpaVehicleRepository = jpaVehicleRepository;
    this.vehicleService = vehicleService;
  }

  @Override
  public void delete(VehicleId vehicleId) {
    vehicleService.validate(vehicleId);

    jpaVehicleRepository.deleteById(vehicleId.toString());
  }

  @Override
  public VehicleId save(Vehicle vehicle) {
    vehicleService.validate(vehicle);

    VehicleEntity vehicleEntity = VehicleEntity.fromDomain(vehicle);
    VehicleEntity savedVehicleEntity = jpaVehicleRepository.save(vehicleEntity);

    return VehicleId.of(savedVehicleEntity.getId());
  }

  @Override
  public long count() {
    return jpaVehicleRepository.count();
  }

  @Override
  public List<Vehicle> findAll(int page, int pageSize) {
    Validate.notNegative(page, "Page");
    Validate.isPositive(pageSize, "pageSize");

    return jpaVehicleRepository.findAll(PageRequest.of(page, pageSize))
        .stream()
        .map(VehicleEntity::toDomain)
        .toList();
  }

  @Override
  public Optional<Vehicle> findById(VehicleId vehicleId) {
    vehicleService.validate(vehicleId);

    return jpaVehicleRepository.findById(vehicleId.toString())
        .map(VehicleEntity::toDomain);
  }
}
