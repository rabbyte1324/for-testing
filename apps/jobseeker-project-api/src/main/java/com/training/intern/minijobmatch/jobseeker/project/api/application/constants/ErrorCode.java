package com.training.intern.minijobmatch.jobseeker.project.api.application.constants;

public enum ErrorCode {
  NONE("000"), FORBIDDEN("403");

  private final String value;

  private ErrorCode(String value) {
    this.value = value;
  }

  public String value() {
    return value;
  }
}
