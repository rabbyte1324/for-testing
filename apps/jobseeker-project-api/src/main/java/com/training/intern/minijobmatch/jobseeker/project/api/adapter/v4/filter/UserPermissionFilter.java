package com.training.intern.minijobmatch.jobseeker.project.api.adapter.v4.filter;

import java.io.IOException;
import java.util.Objects;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import com.training.intern.minijobmatch.exception.ErrorMessage;
import com.training.intern.minijobmatch.exception.ErrorMessages;

@Component("AdapterV4UserPermissionFilter")
public class UserPermissionFilter extends ApplicationFilterBase implements Filter {

  @Value("${server.header.name.user-id}")
  private String userIdHeader;

  @Value("${server.request.attribute.name.user-id}")
  private String userIdRequestAttribute;

  @Override
  public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
      throws IOException, ServletException {

    HttpServletRequest httpRequest = (HttpServletRequest) request;
    ErrorMessages errorMessages = new ErrorMessages();

    String userId = httpRequest.getHeader(userIdHeader);
    if (Objects.isNull(userId) || !isValidUUID(userId)) {
      ErrorMessage errorMessage = new ErrorMessage(HttpStatus.UNAUTHORIZED.value(), "401",
          "The user id is not set.", "", "");
      errorMessages.add(errorMessage);
      setErrorResponse(HttpStatus.UNAUTHORIZED, response, errorMessages);
      return;
    }
    request.setAttribute(this.userIdRequestAttribute, userId);
    chain.doFilter(request, response);
  }

  private boolean isValidUUID(String userId) {
    try {
      UUID.fromString(userId);
      return true;
    } catch (Exception e) {
      return false;
    }
  }

}
