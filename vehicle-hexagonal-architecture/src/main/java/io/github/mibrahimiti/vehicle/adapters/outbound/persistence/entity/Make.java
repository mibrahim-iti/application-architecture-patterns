package io.github.mibrahimiti.vehicle.adapters.outbound.persistence.entity;

import jakarta.persistence.Embeddable;

import io.github.mibrahimiti.vehicle.domain.util.Validate;

@Embeddable
public record Make(String value) {
  public Make {
    Validate.notEmpty(value, "value");
    if (value.length() > 100) {
      throw new IllegalArgumentException("Make cannot exceed 100 characters");
    }
  }

  public static Make of(String value) {
    return new Make(value.trim());
  }
}
