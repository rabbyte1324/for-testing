package com.training.intern.minijobmatch.recruiter.project.api.adapter.v4.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.training.intern.minijobmatch.exception.ErrorMessage;
import com.training.intern.minijobmatch.exception.ErrorMessageIgnore;
import com.training.intern.minijobmatch.exception.ErrorMessages;
import com.training.intern.minijobmatch.recruiter.project.api.adapter.v4.transfer.response.ResponseHeader;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Customizes the error page displayed when a ServletError occurs at the stage of entering the
 * controller
 */
@Controller("AdapterV4ApplicationErrorController")
@RequestMapping("/error")
public class ApplicationErrorController implements ErrorController {
  private final ObjectMapper mapper = new ObjectMapper();
  private final ResponseHeader responseHeader;

  @Value("${enable.dev.error.messages:false}")
  private Boolean enableDevMessage;

  @Autowired
  public ApplicationErrorController(ResponseHeader responseHeader) {
    this.responseHeader = responseHeader;
  }

  public String getErrorPath() {
    return "/error";
  }

  /**
   * A process that switches the display and non-display of detailed error messages for development
   * included in error messages depending on the environment settings
   *
   * @param errorResponse ErrorMessages
   */
  private String convertErrorMessage(ErrorMessages errorResponse) {
    // When development error messages are enabled
    if (this.enableDevMessage) {
      return this.mapper.valueToTree(errorResponse).toString();
    }

    // Set development error messages to be hidden
    this.mapper.addMixIn(ErrorMessage.class, ErrorMessageIgnore.class);

    return this.mapper.valueToTree(errorResponse).toString();
  }

  @RequestMapping(produces = "application/json")
  public ResponseEntity<?> get(HttpServletRequest request, HttpServletResponse response)
      throws Exception {
    ErrorMessage errorMessage;

    switch (response.getStatus()) {
      case 400:
        errorMessage = new ErrorMessage(400, "400", "Invalid request data has been sent",
            "100:BadRequestException", "");
        break;
      case 401:
        errorMessage = new ErrorMessage(401, "401", "Authentication failed",
            "100:JWTVerificationException", "");
        break;
      case 403:
        errorMessage =
            new ErrorMessage(403, "403", "Unauthorized access", "100:JWTVerificationException", "");
        break;
      case 404:
        errorMessage =
            new ErrorMessage(404, "404", "Resource does not exist", "100:NotFoundException", "");
        break;
      case 409:
        errorMessage = new ErrorMessage(409, "409",
            "Request cannot be processed due to resource conflict", "100:ConflictException", "");
        break;
      default:
        errorMessage = new ErrorMessage(response.getStatus(), String.valueOf(response.getStatus()),
            "A problem has occurred", "100:Exception", "");
    }

    // Create an error message list
    ErrorMessages errorMessages = new ErrorMessages();
    errorMessages.add(errorMessage);

    // Return the response
    return ResponseEntity.status(response.getStatus()).headers(this.responseHeader.fullHeader())
        .body(convertErrorMessage(errorMessages));
  }
}
