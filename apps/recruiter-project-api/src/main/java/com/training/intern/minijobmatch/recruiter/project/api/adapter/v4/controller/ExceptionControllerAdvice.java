package com.training.intern.minijobmatch.recruiter.project.api.adapter.v4.controller;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import com.training.intern.minijobmatch.domain.entity.tracking.Tracking;
import com.training.intern.minijobmatch.exception.BadRequestException;
import com.training.intern.minijobmatch.exception.ConflictException;
import com.training.intern.minijobmatch.exception.ErrorMessage;
import com.training.intern.minijobmatch.exception.ErrorMessageIgnore;
import com.training.intern.minijobmatch.exception.ErrorMessages;
import com.training.intern.minijobmatch.exception.ErrorResponseException;
import com.training.intern.minijobmatch.exception.ForbiddenException;
import com.training.intern.minijobmatch.exception.InternalServerErrorException;
import com.training.intern.minijobmatch.exception.NotFoundException;
import com.training.intern.minijobmatch.exception.UnauthorizedException;
import com.training.intern.minijobmatch.recruiter.project.api.adapter.v4.transfer.response.ResponseHeader;

@RestControllerAdvice
public class ExceptionControllerAdvice {
  private ObjectMapper mapper = new ObjectMapper();
  private ResponseHeader responseHeader;
  private Boolean enableDevMessage;
  private String trackingRequestAttributeName;

  @Value("${spring.application.active:local}")
  private String activeProfile;

  public ExceptionControllerAdvice(@Value("${logging.dev.error.messages}") Boolean enableDevMessage,
      @Value("${server.header.name.tracking-id}") String trackingIdHeaderName,
      @Value("${server.request.attribute.name.tracking}") String trackingRequestAttributeName,
      ResponseHeader responseHeader) {
    this.trackingRequestAttributeName = trackingRequestAttributeName;
    this.enableDevMessage = enableDevMessage;
    this.responseHeader = responseHeader;
  }

  /**
   * Header retrieval process: Process that returns the appropriate HttpHeader based on the request
   * method
   *
   * @param request HttpServletRequest
   * @param exception Throwable
   * @throws ClassNotFoundException
   */
  private HttpHeaders findResponseHeader(HttpServletRequest request) {
    String method = request.getMethod();

    if ("GET".equals(method)) {
      return this.responseHeader.getHeader();
    }

    if ("POST".equals(method)) {
      return this.responseHeader.postHeader();
    }

    if ("PUT".equals(method)) {
      return this.responseHeader.putHeader();
    }

    if ("DELETE".equals(method)) {
      return this.responseHeader.deleteHeader();
    }

    return this.responseHeader.fullHeader();
  }

  private String convertStackTraceAsString(Throwable exception) {
    try {
      // Get stack trace string
      StringWriter sw = new StringWriter();
      exception.printStackTrace(new PrintWriter(sw));
      String stackTrace = sw.toString();

      // Create map for JSON
      Map<String, Object> errorInfo = new HashMap<>();
      errorInfo.put("exception", exception.getClass().getName());
      errorInfo.put("message", exception.getMessage());
      errorInfo.put("stackTrace", stackTrace);

      // Convert to JSON
      ObjectMapper objectMapper = new ObjectMapper();
      return objectMapper.writeValueAsString(errorInfo);

    } catch (Exception e) {
      return "";
    }
  }

  /**
   * Process to toggle the display/hiding of detailed development error messages included in error
   * messages based on the operating environment settings
   *
   * @param errorResponse ErrorMessages
   * @return
   */
  private String convertErrorMessage(ErrorMessages errorResponse) {
    // If development error messages are enabled
    if (this.enableDevMessage) {
      return this.mapper.valueToTree(errorResponse).toString();
    }

    // Set development error messages to be hidden
    this.mapper.addMixIn(ErrorMessage.class, ErrorMessageIgnore.class);

    // Return error messages with development error messages hidden
    return this.mapper.valueToTree(errorResponse).toString();
  }

  /**
   * Common log output process: Log level: warn (* the process is exactly the same as error, but
   * separated as the process may change depending on the level)
   *
   * @param request HttpServletRequest
   * @param exception Throwable
   * @throws ClassNotFoundException
   */
  private void logWarn(HttpServletRequest request, Throwable exception, int statusCode,
      String errorCode) throws ClassNotFoundException {
    // Get error source information
    String method = request.getMethod();
    String uri = request.getRequestURI();

    // Get tracking ID
    Tracking tracking = (Tracking) request.getAttribute(this.trackingRequestAttributeName);
    String trackingIdAsString =
        (!Objects.isNull(tracking) && !Objects.isNull(tracking.getTrackingId())
            && !Objects.isNull(tracking.getTrackingId().getValue()))
                ? tracking.getTrackingId().getValue()
                : "";

    // Initialize logger according to exception type
    Logger logger;
    if (exception instanceof ErrorResponseException) {
      ErrorResponseException e = (ErrorResponseException) exception;
      logger = LoggerFactory.getLogger(e.getCalledClass());
    } else {
      String className = Thread.currentThread().getStackTrace()[2].getClassName();
      Class<?> forName = Class.forName(className);
      logger = LoggerFactory.getLogger(forName);
    }

    // Log output: Base log output
    String logMessage = String.format("⚠️ [%s][%s] %s %s:%s | %s -> ( %s )", trackingIdAsString,
        this.getClass().getSimpleName(), statusCode, method, uri, errorCode,
        exception.getMessage());
    logger.error(logMessage);

    // Get stack trace (JSON string)
    String stackTraceAsString = this.convertStackTraceAsString(exception);

    // If stack trace (JSON string) cannot be obtained, end processing
    if (stackTraceAsString.isEmpty())
      return;

    // Log output: stacktrace json
    String logStackTrace = String.format("⚠️ [%s][%s] %s %s:%s | %s -> %s", trackingIdAsString,
        this.getClass().getSimpleName(), statusCode, method, uri, errorCode, stackTraceAsString);
    logger.error(logStackTrace);
  }

  /**
   * Common log output process: Log level: error (* the process is exactly the same as warn, but
   * separated as the process may change depending on the level)
   *
   * @param request HttpServletRequest
   * @param exception Throwable
   * @throws ClassNotFoundException
   * @throws JsonProcessingException
   */
  private void logError(HttpServletRequest request, Throwable exception, int statusCode,
      String errorCode) throws ClassNotFoundException {
    // Get error source information
    String method = request.getMethod();
    String uri = request.getRequestURI();

    // Get tracking ID
    Tracking tracking = (Tracking) request.getAttribute(this.trackingRequestAttributeName);
    String trackingIdAsString =
        (!Objects.isNull(tracking) && !Objects.isNull(tracking.getTrackingId())
            && !Objects.isNull(tracking.getTrackingId().getValue()))
                ? tracking.getTrackingId().getValue()
                : "";

    // Initialize logger according to exception type
    Logger logger;
    if (exception instanceof ErrorResponseException) {
      ErrorResponseException e = (ErrorResponseException) exception;
      logger = LoggerFactory.getLogger(e.getCalledClass());
    } else {
      String className = Thread.currentThread().getStackTrace()[2].getClassName();
      Class<?> forName = Class.forName(className);
      logger = LoggerFactory.getLogger(forName);
    }

    // Log output: Base log output
    String logMessage = String.format("❌ [%s][%s] %s %s:%s | %s -> ( %s )", trackingIdAsString,
        this.getClass().getSimpleName(), statusCode, method, uri, errorCode,
        exception.getMessage());
    logger.error(logMessage);

    // Get stack trace (JSON string)
    String stackTraceAsString = this.convertStackTraceAsString(exception);

    // If stack trace (JSON string) cannot be obtained, end processing
    if (stackTraceAsString.isEmpty())
      return;

    // Log output: stacktrace json
    String logStackTrace = String.format("❌ [%s][%s] %s %s:%s | %s -> %s", trackingIdAsString,
        this.getClass().getSimpleName(), statusCode, method, uri, errorCode, stackTraceAsString);
    logger.error(logStackTrace);
  }

  /**
   * Handles error responses when UnauthorizedException class exceptions or child class exceptions
   * occur.
   *
   * @param exception UnauthorizedException
   * @return
   * @throws ClassNotFoundException
   */
  @ExceptionHandler(value = UnauthorizedException.class)
  public ResponseEntity<String> unauthorizedHandle(UnauthorizedException exception,
      HttpServletRequest request) throws ClassNotFoundException {
    // Get status code (401)
    int statusCode = HttpStatus.UNAUTHORIZED.value();
    String errorCode = "39481265";

    // Output error log
    logWarn(request, exception, statusCode, errorCode);

    // Create error message
    ErrorMessage errorMessage = new ErrorMessage(statusCode, errorCode, "Authentication failed",
        exception.getMessage(), "");

    // Create error message list
    ErrorMessages errorMessages = new ErrorMessages();
    errorMessages.add(errorMessage);

    // Output response
    return ResponseEntity.status(statusCode).headers(this.findResponseHeader(request))
        .body(convertErrorMessage(errorMessages));
  }

  /**
   * Handles error responses when BadRequestException class exceptions or child class exceptions
   * occur.
   *
   * @param exception BadRequestException
   * @return
   * @throws ClassNotFoundException
   */
  @ExceptionHandler(value = BadRequestException.class)
  public ResponseEntity<String> badRequestHandle(BadRequestException exception,
      HttpServletRequest request) throws ClassNotFoundException {
    // Get status code (400)
    int statusCode = HttpStatus.BAD_REQUEST.value();
    String errorCode = "35928527";

    // Output error log
    logWarn(request, exception, statusCode, errorCode);

    // Create error message
    ErrorMessage errorMessage =
        new ErrorMessage(statusCode, errorCode, "Invalid request data", exception.getMessage(), "");

    // Create error message list
    ErrorMessages errorMessages = new ErrorMessages();
    errorMessages.add(errorMessage);

    // Output response
    return ResponseEntity.status(statusCode).headers(this.findResponseHeader(request))
        .body(convertErrorMessage(errorMessages));
  }

  /**
   * Handles error responses when MethodArgumentNotValidException class exceptions occur.
   *
   * @param exception MethodArgumentNotValidException
   * @param request HttpServletRequest
   * @return
   * @throws ClassNotFoundException
   */
  @ExceptionHandler(value = MethodArgumentNotValidException.class)
  public ResponseEntity<String> badRequestHandle(MethodArgumentNotValidException exception,
      HttpServletRequest request) throws ClassNotFoundException {
    // Get status code (400)
    int statusCode = HttpStatus.BAD_REQUEST.value();
    String errorCode = "30613118";

    // Output error log
    logWarn(request, exception, statusCode, errorCode);

    // Create error message
    ErrorMessage errorMessage =
        new ErrorMessage(statusCode, errorCode, "Invalid request data", exception.getMessage(), "");

    // Create error message list
    ErrorMessages errorMessages = new ErrorMessages();
    errorMessages.add(errorMessage);

    // Output response
    return ResponseEntity.status(statusCode).headers(this.findResponseHeader(request))
        .body(convertErrorMessage(errorMessages));
  }

  /**
   * Handles error responses when ForbiddenException class exceptions or child class exceptions
   * occur.
   *
   * @param exception ForbiddenException
   * @return
   * @throws ClassNotFoundException
   */
  @ExceptionHandler(value = ForbiddenException.class)
  public ResponseEntity<String> forbiddenHandle(ForbiddenException exception,
      HttpServletRequest request) throws ClassNotFoundException {
    // Get status code (403)
    int statusCode = HttpStatus.FORBIDDEN.value();
    String errorCode = "35415731";

    // Output error log
    logWarn(request, exception, statusCode, errorCode);

    // Create error message
    ErrorMessage errorMessage = new ErrorMessage(statusCode, errorCode,
        "Access to this resource is forbidden", exception.getMessage(), "");

    // Create error message list
    ErrorMessages errorMessages = new ErrorMessages();
    errorMessages.add(errorMessage);

    // Output response
    return ResponseEntity.status(statusCode).headers(this.findResponseHeader(request))
        .body(convertErrorMessage(errorMessages));
  }

  /**
   * Handles error responses when NoResourceFoundException class exceptions or child class
   * exceptions occur.
   *
   * @param exception NoResourceFoundException
   * @return
   * @throws ClassNotFoundException
   */
  @ExceptionHandler(value = NoResourceFoundException.class)
  public ResponseEntity<String> noResourceFoundHandle(NoResourceFoundException exception,
      HttpServletRequest request) throws ClassNotFoundException {
    // Get status code (404)
    int statusCode = HttpStatus.NOT_FOUND.value();
    String errorCode = "43519221";

    // Output error log
    logWarn(request, exception, statusCode, errorCode);

    // Create error message
    ErrorMessage errorMessage =
        new ErrorMessage(statusCode, errorCode, "Page not found", exception.getMessage(), "");

    // Create error message list
    ErrorMessages errorMessages = new ErrorMessages();
    errorMessages.add(errorMessage);

    // Output response
    return ResponseEntity.status(statusCode).headers(this.findResponseHeader(request))
        .body(convertErrorMessage(errorMessages));
  }

  /**
   * Handles error responses when NotFoundException class exceptions or child class exceptions
   * occur.
   *
   * @param exception NotFoundException
   * @return
   * @throws ClassNotFoundException
   */
  @ExceptionHandler(value = NotFoundException.class)
  public ResponseEntity<String> notFoundHandle(NotFoundException exception,
      HttpServletRequest request) throws ClassNotFoundException {
    // Get status code (404)
    int statusCode = HttpStatus.NOT_FOUND.value();
    String errorCode = "43519221";

    // Output error log
    logWarn(request, exception, statusCode, errorCode);

    // Create error message
    ErrorMessage errorMessage =
        new ErrorMessage(statusCode, errorCode, "Page not found", exception.getMessage(), "");

    // Create error message list
    ErrorMessages errorMessages = new ErrorMessages();
    errorMessages.add(errorMessage);

    // Output response
    return ResponseEntity.status(statusCode).headers(this.findResponseHeader(request))
        .body(convertErrorMessage(errorMessages));
  }

  /**
   * Handles error responses when ConflictException class exceptions or child class exceptions
   * occur.
   *
   * @param exception InternalServerErrorException
   * @return
   * @throws ClassNotFoundException
   */
  @ExceptionHandler(value = ConflictException.class)
  public ResponseEntity<String> conflictErrorHandle(ConflictException exception,
      HttpServletRequest request) throws ClassNotFoundException {
    // Create status code
    int statusCode = HttpStatus.CONFLICT.value();
    String errorCode = "33082024";

    // Output error log
    logWarn(request, exception, statusCode, errorCode);

    // Create error message
    ErrorMessage errorMessage = new ErrorMessage(statusCode, errorCode,
        "Processing failed due to a conflict", exception.getMessage(), "");

    // Create error message list
    ErrorMessages errorMessages = new ErrorMessages();
    errorMessages.add(errorMessage);

    // Output response
    return ResponseEntity.status(statusCode).headers(this.findResponseHeader(request))
        .body(convertErrorMessage(errorMessages));
  }

  /**
   * Handles error responses when InternalServerErrorException class exceptions or child class
   * exceptions occur.
   *
   * @param exception InternalServerErrorException
   * @return
   * @throws ClassNotFoundException
   */
  @ExceptionHandler(value = InternalServerErrorException.class)
  public ResponseEntity<String> internalServerErrorHandle(InternalServerErrorException exception,
      HttpServletRequest request) throws ClassNotFoundException {
    // Create status code
    int statusCode = HttpStatus.INTERNAL_SERVER_ERROR.value();
    String errorCode = "47525272";

    // Output error log
    logError(request, exception, statusCode, errorCode);

    // Create error message
    ErrorMessage errorMessage =
        new ErrorMessage(statusCode, errorCode, "Something went wrong", exception.getMessage(), "");

    // Create error message list
    ErrorMessages errorMessages = new ErrorMessages();
    errorMessages.add(errorMessage);

    // Output response
    return ResponseEntity.status(statusCode).headers(this.findResponseHeader(request))
        .body(convertErrorMessage(errorMessages));
  }

  /**
   * Handles error responses when Throwable class exceptions or child class exceptions occur.
   *
   * @param exception Throwable
   * @return
   * @throws ClassNotFoundException
   */
  @ExceptionHandler(value = Throwable.class)
  public ResponseEntity<String> throwableHandle(Throwable exception, HttpServletRequest request)
      throws ClassNotFoundException {
    if (this.shouldPrintStackTrace()) {
      exception.printStackTrace();
    }
    // Create status code
    int statusCode = HttpStatus.INTERNAL_SERVER_ERROR.value();
    String errorCode = "40441977";

    // Output error log
    logError(request, exception, statusCode, errorCode);

    // Create error message
    ErrorMessage errorMessage =
        new ErrorMessage(statusCode, errorCode, "Something went wrong", exception.getMessage(), "");

    // Create error message list
    ErrorMessages errorMessages = new ErrorMessages();
    errorMessages.add(errorMessage);

    // Output response
    return ResponseEntity.status(statusCode).headers(this.findResponseHeader(request))
        .body(convertErrorMessage(errorMessages));
  }

  private boolean shouldPrintStackTrace() {
    return activeProfile == null || activeProfile.isEmpty()
        || "local".equalsIgnoreCase(activeProfile) || "dev".equalsIgnoreCase(activeProfile);
  }
}
