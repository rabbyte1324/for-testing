package com.training.intern.minijobmatch.recruiter.project.api.application.builder;

import java.util.Objects;

import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;

import com.training.intern.minijobmatch.exception.ErrorMessages;
import com.training.intern.minijobmatch.exception.ErrorResponseException;
import com.training.intern.minijobmatch.exception.InternalServerErrorException;
import com.training.intern.minijobmatch.exception.BadRequestException;
import com.training.intern.minijobmatch.exception.UnauthorizedException;
import com.training.intern.minijobmatch.recruiter.project.api.application.constants.ErrorCode;
import com.training.intern.minijobmatch.exception.ForbiddenException;
import com.training.intern.minijobmatch.exception.NotFoundException;
import com.training.intern.minijobmatch.exception.ConflictException;
import com.training.intern.minijobmatch.exception.ErrorMessage;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class ErrorBuilder {
  private boolean hasSingleError;
  private String code;
  private String devMessage;
  private String devInfo;
  private String logMessage;
  private String userMessage;
  private BindingResult bindingResult;
  private ErrorMessages errorMessages;
  private HttpStatus status;
  private Throwable e;
  private Class<?> calledClass;

  public ErrorBuilder status500(Throwable e) {
    this.status = HttpStatus.INTERNAL_SERVER_ERROR;
    this.e = e;
    try {
      this.calledClass = Class.forName(Thread.currentThread().getStackTrace()[2].getClassName());
    } catch (ClassNotFoundException ex) {
      throw new IllegalStateException("Failed to get class name from stack trace", ex);
    }
    return this;
  }

  public ErrorBuilder status400() {
    this.status = HttpStatus.BAD_REQUEST;
    try {
      this.calledClass = Class.forName(Thread.currentThread().getStackTrace()[2].getClassName());
    } catch (ClassNotFoundException ex) {
      throw new IllegalStateException("Failed to get class name from stack trace", ex);
    }
    return this;
  }

  public ErrorBuilder status400(BindingResult bindingResult) {
    this.status = HttpStatus.BAD_REQUEST;
    this.bindingResult = bindingResult;
    try {
      this.calledClass = Class.forName(Thread.currentThread().getStackTrace()[2].getClassName());
    } catch (ClassNotFoundException ex) {
      throw new IllegalStateException("Failed to get class name from stack trace", ex);
    }
    return this;
  }

  public ErrorBuilder status401() {
    this.status = HttpStatus.UNAUTHORIZED;
    try {
      this.calledClass = Class.forName(Thread.currentThread().getStackTrace()[2].getClassName());
    } catch (ClassNotFoundException ex) {
      throw new IllegalStateException("Failed to get class name from stack trace", ex);
    }
    return this;
  }

  public ErrorBuilder status403() {
    this.status = HttpStatus.FORBIDDEN;
    try {
      this.calledClass = Class.forName(Thread.currentThread().getStackTrace()[2].getClassName());
    } catch (ClassNotFoundException ex) {
      throw new IllegalStateException("Failed to get class name from stack trace", ex);
    }
    return this;
  }

  public ErrorBuilder status404() {
    this.status = HttpStatus.NOT_FOUND;
    try {
      this.calledClass = Class.forName(Thread.currentThread().getStackTrace()[2].getClassName());
    } catch (ClassNotFoundException ex) {
      throw new IllegalStateException("Failed to get class name from stack trace", ex);
    }
    return this;
  }

  public ErrorBuilder status409() {
    this.status = HttpStatus.CONFLICT;
    try {
      this.calledClass = Class.forName(Thread.currentThread().getStackTrace()[2].getClassName());
    } catch (ClassNotFoundException ex) {
      throw new IllegalStateException("Failed to get class name from stack trace", ex);
    }
    return this;
  }

  public ErrorBuilder withCode(ErrorCode errorCode) {
    if (!hasSingleError) {
      throw new IllegalStateException(
          "Cannot set code for multiple errors. Use withErrorCode(ErrorCode) instead.");
    }
    this.code = errorCode.value();
    return this;
  }

  public ErrorBuilder withUserMessage(String userMessage) {
    if (!hasSingleError) {
      throw new IllegalStateException(
          "Cannot set user message for multiple errors. Use withUserMessage(String) instead.");
    }
    this.userMessage = userMessage;
    return this;
  }

  public ErrorBuilder withDevMessage(String devMessage) {
    if (!hasSingleError) {
      throw new IllegalStateException(
          "Cannot set developer message for multiple errors. Use withDevMessage(String) instead.");
    }
    this.devMessage = devMessage;
    return this;
  }

  public ErrorBuilder withErrorMessages(ErrorMessages errorMessages) {
    if (hasSingleError) {
      throw new IllegalStateException(
          "Cannot set error messages for a single error. Use withErrorMessages(ErrorMessages) instead.");
    }
    this.errorMessages = errorMessages;
    return this;
  }

  public ErrorBuilder withDevInfo(String devInfo) {
    if (!hasSingleError) {
      throw new IllegalStateException(
          "Cannot set developer info for multiple errors. Use withDevInfo(String) instead.");
    }
    this.devInfo = devInfo;
    return this;
  }

  public ErrorBuilder withLogMessage(String logMessage) {
    this.logMessage = logMessage;
    return this;
  }

  public ErrorBuilder singleError() {
    this.hasSingleError = true;
    return this;
  }

  public ErrorResponseException build() {

    if (Objects.isNull(status)) {
      status = HttpStatus.INTERNAL_SERVER_ERROR;
      e = new Throwable();
    }

    if (Objects.isNull(code)) {
      code = ErrorCode.NONE.value();
    }

    if (hasSingleError && Objects.nonNull(bindingResult)) {
      throw new IllegalStateException(
          "BindingResult cannot be set for single error. Use withErrorMessages(ErrorMessages) instead.");
    }

    if (Objects.nonNull(bindingResult) && Objects.nonNull(errorMessages)) {
      throw new IllegalStateException(
          "BindingResult and ErrorMessages cannot be set at the same time. Use one or the other.");
    }

    if (hasSingleError && Objects.nonNull(errorMessages)) {
      throw new IllegalStateException(
          "Single error cannot have multiple error messages. Use withErrorMessages(ErrorMessages) instead.");
    }

    if (!hasSingleError && Objects.isNull(bindingResult) && Objects.isNull(errorMessages)) {
      throw new IllegalStateException("Either BindingResult or ErrorMessages must be set.");
    }

    ErrorMessages errorMessages = new ErrorMessages();

    if (hasSingleError) {
      ErrorMessage errorMessage = new ErrorMessage();
      errorMessage.setStatus(status.value());
      errorMessage.setUserMessage(userMessage);
      errorMessage.setDevMessage(devMessage);
      if (Objects.isNull(devInfo)) {
        errorMessage.setDevInfo("No additional developer info provided.");
      }
      if (Objects.nonNull(devInfo)) {
        errorMessage.setDevInfo(devInfo);
      }
      errorMessage.setCode(code);
      errorMessages.add(errorMessage);
    }

    if (Objects.nonNull(bindingResult)) {
      bindingResult.getAllErrors().stream().map(ErrorMessage::new).forEach(errorMessages::add);
      logMessage = bindingResult.getAllErrors().toString();
    }

    if (Objects.nonNull(this.errorMessages)) {
      errorMessages = this.errorMessages;
      if (Objects.isNull(logMessage)) {
        // devMessageを結合してログに出力
        logMessage = errorMessages.getErrors().stream().map(ErrorMessage::getDevMessage)
            .reduce(", ", String::concat);
      }
    }

    if (Objects.isNull(logMessage) && hasSingleError) {
      if (Objects.isNull(devMessage)) {
        throw new IllegalStateException(
            "Developer message must be set for single error when logMessage is not provided.");
      }
      logMessage = devMessage;
    }

    switch (status) {
      case INTERNAL_SERVER_ERROR:
        return new InternalServerErrorException(logMessage, errorMessages, e, calledClass);
      case BAD_REQUEST:
        return new BadRequestException(logMessage, errorMessages, calledClass);
      case UNAUTHORIZED:
        return new UnauthorizedException(logMessage, calledClass);
      case FORBIDDEN:
        return new ForbiddenException(logMessage, calledClass);
      case NOT_FOUND:
        return new NotFoundException(logMessage, calledClass);
      case CONFLICT:
        return new ConflictException(logMessage, calledClass);
      default:
        throw new IllegalStateException(
            "Unexpected status: " + status + ". Please use a valid HTTP status code.");
    }
  }

}
