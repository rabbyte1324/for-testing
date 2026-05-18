package com.training.intern.minijobmatch.domain.value.project.application;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum ProjectApplicationStatus {
  PENDING(1), ACCEPTED(2), REJECTED(3);

  private final int value;

  ProjectApplicationStatus(int value) {
    this.value = value;
  }

  @JsonValue
  public int getValue() {
    return value;
  }

  @JsonCreator
  public static ProjectApplicationStatus fromValue(int value) {
    for (ProjectApplicationStatus status : ProjectApplicationStatus.values()) {
      if (status.value == value) {
        return status;
      }
    }

    throw new IllegalArgumentException("Invalid ProjectApplicationStatus value: " + value);
  }

  public static ProjectApplicationStatus fromValue(Integer value) {
    if (value == null) {
      throw new IllegalArgumentException("ProjectApplicationStatus value cannot be null");
    }
    return fromValue(value.intValue());
  }

  public boolean isPending() {
    return this == PENDING;
  }

  public boolean isAccepted() {
    return this == ACCEPTED;
  }

  public boolean isRejected() {
    return this == REJECTED;
  }

  public boolean isProcessed() {
    return this == ACCEPTED || this == REJECTED;
  }

  public boolean needsReview() {
    return this == PENDING;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }
}
