package io.github.mibrahimiti.vehicle.adapters.outbound.persistence;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import io.github.mibrahimiti.vehicle.adapters.outbound.persistence.entity.VehicleEntity;
import io.github.mibrahimiti.vehicle.domain.model.Vehicle;
import io.github.mibrahimiti.vehicle.domain.model.VehicleId;
import io.github.mibrahimiti.vehicle.ports.out.VehicleRepositoryQueryPort;

@Component
@Transactional(readOnly = true)
public class JpaVehicleRepositoryQueryAdapter implements VehicleRepositoryQueryPort {
  private final SpringJpaVehicleRepository jpaVehicleRepository;

  public JpaVehicleRepositoryQueryAdapter(SpringJpaVehicleRepository jpaVehicleRepository) {
    this.jpaVehicleRepository = jpaVehicleRepository;
  }

  @Override
  public long count() {
    return jpaVehicleRepository.count();
  }

  @Override
  public List<Vehicle> findAll(int page, int size) {
    return jpaVehicleRepository.findAll(PageRequest.of(page, size))
        .stream()
        .map(VehicleEntity::toDomain)
        .toList();
  }

  @Override
  public Optional<Vehicle> findById(VehicleId id) {
    return jpaVehicleRepository.findById(id.toString())
        .map(VehicleEntity::toDomain);
  }
}
