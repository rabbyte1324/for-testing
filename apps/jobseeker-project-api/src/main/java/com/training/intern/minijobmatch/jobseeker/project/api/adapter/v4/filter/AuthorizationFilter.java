package com.training.intern.minijobmatch.jobseeker.project.api.adapter.v4.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import com.training.intern.minijobmatch.domain.entity.tracking.Tracking;
import com.training.intern.minijobmatch.domain.value.tracking.TrackingId;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import java.io.IOException;
import java.util.Objects;

@Component("AdapterV4AuthorizationFilter")
public class AuthorizationFilter extends ApplicationFilterBase implements Filter {
  @Value("${environment}")
  private String environment;

  @Value("${server.header.name.tracking-id}")
  private String trackingIdHeaderName;

  @Value("${server.request.attribute.name.tracking}")
  private String trackingRequestAttributeName;

  @Override
  public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
      throws IOException, ServletException {

    HttpServletRequest httpRequest = (HttpServletRequest) request;

    String path = httpRequest.getServletPath();

    String trackingId = !Objects.isNull(httpRequest.getHeader(this.trackingIdHeaderName))
        ? httpRequest.getHeader(this.trackingIdHeaderName)
        : new TrackingId().getValue();

    Tracking tracking = new Tracking();
    tracking.setTrackingId(new TrackingId(trackingId));
    request.setAttribute(this.trackingRequestAttributeName, tracking);

    if (path.toLowerCase().contains("health") || path.toLowerCase().startsWith("/actuator/")) {
      chain.doFilter(request, response);
      return;
    }

    chain.doFilter(request, response);
  }
}
