package com.training.intern.minijobmatch.exception;

public class InternalServerErrorException extends ErrorResponseException {
  private static final long serialVersionUID = 561181926807682349L;

  public InternalServerErrorException(String logMessage, ErrorMessages errorMessages, Throwable e,
      Class<?> calledClass) {
    super(logMessage, errorMessages, e, calledClass);
  }
}
