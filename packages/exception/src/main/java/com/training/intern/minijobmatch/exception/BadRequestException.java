package com.training.intern.minijobmatch.exception;

public class BadRequestException extends ErrorResponseException {
  private static final long serialVersionUID = 202406110001L;

  public BadRequestException(String logMessage, Class<?> calledClass) {
    super(logMessage, calledClass);
  }

  public BadRequestException(String logMessage, ErrorMessages errorMessages, Class<?> calledClass) {
    super(logMessage, errorMessages, calledClass);
  }
}
