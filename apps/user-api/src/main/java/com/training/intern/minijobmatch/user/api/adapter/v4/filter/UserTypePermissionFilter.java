package com.training.intern.minijobmatch.user.api.adapter.v4.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import com.training.intern.minijobmatch.domain.entity.UserType;
import com.training.intern.minijobmatch.exception.ErrorMessage;
import com.training.intern.minijobmatch.exception.ErrorMessages;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@Component("AdapterV4UserTypePermissionFilter")
public class UserTypePermissionFilter extends ApplicationFilterBase implements Filter {
  @Value("${server.header.name.user-type}")
  private String userTypeHeaderName;

  @Value("${server.request.attribute.name.usertype}")
  private String userTypeRequestAttributeName;

  private final String PREFIX = "/v4/user";

  private List<UserType> allowedUserTypes = new ArrayList<UserType>() {
    private static final long serialVersionUID = 4053815206996445215L;
    {
      add(UserType.RECRUITER);
      add(UserType.JOBSEEKER);
    }
  };

  @Override
  public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
      throws IOException, ServletException {
    HttpServletRequest httpRequest = (HttpServletRequest) request;

    String path = httpRequest.getServletPath();

    ErrorMessages errorMessages = new ErrorMessages();
    Logger logger = LoggerFactory.getLogger(this.getClass());

    String requestUserType = httpRequest.getHeader(this.userTypeHeaderName);

    if (Objects.isNull(requestUserType) || requestUserType.isBlank()) {
      ErrorMessage errorMessage = new ErrorMessage(HttpStatus.FORBIDDEN.value(), "403",
          "The user type is not set.", "", "");
      errorMessages.add(errorMessage);
      setErrorResponse(HttpStatus.FORBIDDEN, response, errorMessages);
      logger.warn("{} \"{}\" {} {}", httpRequest.getMethod(), path, errorMessage.getStatus(),
          errorMessage.getUserMessage());
      return;
    }

    UserType userType;
    try {
      userType = Arrays.stream(UserType.values())
          .filter(e -> e.value().equals(Integer.valueOf(requestUserType))).findFirst().orElse(null);
    } catch (NumberFormatException e) {
      userType = null;
    }

    if (Objects.isNull(userType)) {
      ErrorMessage errorMessage = new ErrorMessage(HttpStatus.FORBIDDEN.value(), "403",
          "The user type is not set correctly.", "", "");
      errorMessages.add(errorMessage);
      setErrorResponse(HttpStatus.FORBIDDEN, response, errorMessages);
      logger.warn("{} \"{}\" {} {}", httpRequest.getMethod(), path, errorMessage.getStatus(),
          errorMessage.getUserMessage());
      return;
    }

    if (!this.allowedUserTypes.contains(userType)) {
      ErrorMessage errorMessage = new ErrorMessage(HttpStatus.FORBIDDEN.value(), "403",
          "The user type is not allowed to access this resource.", "", "");
      errorMessages.add(errorMessage);
      setErrorResponse(HttpStatus.FORBIDDEN, response, errorMessages);
      logger.warn("{} \"{}\" {} {}", httpRequest.getMethod(), path, errorMessage.getStatus(),
          errorMessage.getUserMessage());
      return;
    }

    if ((UserType.isRecruiter(userType) || UserType.isJobseeker(userType))
        && !path.toLowerCase().startsWith(this.PREFIX)) {
      ErrorMessage errorMessage = new ErrorMessage(HttpStatus.FORBIDDEN.value(), "403",
          "The user type is not allowed to access this resource.", "", "");
      errorMessages.add(errorMessage);
      setErrorResponse(HttpStatus.FORBIDDEN, response, errorMessages);
      logger.warn("{} \"{}\" {} {}", httpRequest.getMethod(), path, errorMessage.getStatus(),
          errorMessage.getUserMessage());
      return;
    }

    request.setAttribute(this.userTypeRequestAttributeName, userType);

    chain.doFilter(request, response);
  }
}
