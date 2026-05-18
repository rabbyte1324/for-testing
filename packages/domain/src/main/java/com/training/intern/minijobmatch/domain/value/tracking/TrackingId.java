package com.training.intern.minijobmatch.domain.value.tracking;

import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonValue;

import lombok.Data;

@Data
public class TrackingId {

  private final String PREFIX = "tracking-id-";

  @JsonValue
  private String value;

  public TrackingId() {
    this.value = PREFIX + UUID.randomUUID().toString();
  }

  public TrackingId(String value) {
    this.value = value;
  }

  @Override
  public String toString() {
    return value;
  }

}
