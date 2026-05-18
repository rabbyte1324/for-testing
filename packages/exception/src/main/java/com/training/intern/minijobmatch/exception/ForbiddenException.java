package com.training.intern.minijobmatch.exception;

public class ForbiddenException extends ErrorResponseException {
  private static final long serialVersionUID = 202406110001L;

  public ForbiddenException(String logMessage, Class<?> calledClass) {
    super(logMessage, calledClass);
  }
}
