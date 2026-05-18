package com.training.intern.minijobmatch.exception;

public class NotFoundException extends ErrorResponseException {
  private static final long serialVersionUID = 202406110001L;

  public NotFoundException(String logMessage, Class<?> calledClass) {
    super(logMessage, calledClass);
  }
}
