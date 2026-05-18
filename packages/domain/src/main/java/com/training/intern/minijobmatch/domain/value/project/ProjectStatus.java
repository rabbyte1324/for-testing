package com.training.intern.minijobmatch.domain.value.project;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum ProjectStatus {
  OPEN(1), IN_PROGRESS(2), CANCELED(3);

  private final int value;

  ProjectStatus(int value) {
    this.value = value;
  }

  @JsonValue
  public int getValue() {
    return value;
  }

  @JsonCreator
  public static ProjectStatus fromValue(int value) {
    for (ProjectStatus status : ProjectStatus.values()) {
      if (status.value == value) {
        return status;
      }
    }
    return null;
  }

  public static ProjectStatus fromValue(Integer value) {
    if (value == null) {
      throw new IllegalArgumentException("ProjectStatus value cannot be null");
    }
    return fromValue(value.intValue());
  }

  public boolean isActive() {
    return this == OPEN || this == IN_PROGRESS;
  }

  public boolean canStart() {
    return this == OPEN;
  }

  public boolean canCancel() {
    return this == OPEN;
  }

  public boolean isTerminated() {
    return this == CANCELED;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }
}
