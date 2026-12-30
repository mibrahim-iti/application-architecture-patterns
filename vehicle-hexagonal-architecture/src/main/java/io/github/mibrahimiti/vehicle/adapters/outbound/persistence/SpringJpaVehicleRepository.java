package io.github.mibrahimiti.vehicle.adapters.outbound.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import io.github.mibrahimiti.vehicle.adapters.outbound.persistence.entity.VehicleEntity;

@Repository
public interface SpringJpaVehicleRepository extends JpaRepository<VehicleEntity, String> {
}
