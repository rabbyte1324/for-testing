package com.training.intern.minijobmatch.exception;

public class UnauthorizedException extends ErrorResponseException {
  private static final long serialVersionUID = 202406110001L;

  public UnauthorizedException(String logMessage, Class<?> calledClass) {
    super(logMessage, calledClass);
  }
}
