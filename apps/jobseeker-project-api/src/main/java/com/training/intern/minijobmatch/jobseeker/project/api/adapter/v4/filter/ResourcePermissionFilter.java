package com.training.intern.minijobmatch.jobseeker.project.api.adapter.v4.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import com.training.intern.minijobmatch.exception.ErrorMessage;
import com.training.intern.minijobmatch.exception.ErrorMessages;
import com.training.intern.minijobmatch.jobseeker.project.api.application.constants.ErrorCode;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import java.io.IOException;
import java.util.List;

@Component("AdapterV4ResourcePermissionFilter")
public class ResourcePermissionFilter extends ApplicationFilterBase implements Filter {

  // Add allow endpoint to here
  private final List<String> ALLOW_PATHS = List.of(
  //@formatter:off
    "/v4/jobseeker"
    //@formatter:on
  );

  @Override
  public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
      throws IOException, ServletException {

    HttpServletRequest httpRequest = (HttpServletRequest) request;
    String path = httpRequest.getServletPath();

    // Only allow paths in ALLOW_PATHS
    if (path == null || !ALLOW_PATHS.contains(path)) {
      ErrorMessages errorMessages = new ErrorMessages();
      ErrorMessage errorMessage = new ErrorMessage(HttpStatus.FORBIDDEN.value(),
          ErrorCode.FORBIDDEN.value(), "Access to this resource is not allowed",
          "Resource access denied by security policy", "");
      errorMessages.add(errorMessage);
      setErrorResponse(HttpStatus.FORBIDDEN, response, errorMessages);
      return;
    }
    chain.doFilter(request, response);
  }
}
