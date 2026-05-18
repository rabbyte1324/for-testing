package com.training.intern.minijobmatch.recruiter.project.api.adapter.v4.filter;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletResponse;
import com.training.intern.minijobmatch.exception.ErrorMessage;
import com.training.intern.minijobmatch.exception.ErrorMessageIgnore;
import com.training.intern.minijobmatch.exception.ErrorMessages;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.io.Writer;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;

/**
 * Filterはprivateメソッドが多いので基底クラスでまとめれる処理はまとめる
 *
 */
abstract class ApplicationFilterBase {
  private ObjectMapper mapper = new ObjectMapper();

  @Value("${enable.dev.error.messages:false}")
  private Boolean enableDevMessage;

  @Value("${minijobmatch.csrf.access.allow.origin:*}")
  private String allowOrigin;

  /**
   * Set error response
   *
   * @param response
   * @throws UnsupportedEncodingException
   * @throws IOException
   */
  public void setErrorResponse(HttpStatus status, ServletResponse response,
      ErrorMessages errorMessages) throws UnsupportedEncodingException, IOException {
    response.setContentType("application/json");
    response.setCharacterEncoding("utf-8");

    HttpServletResponse servletResponse = (HttpServletResponse) response;
    servletResponse.setStatus(status.value());
    servletResponse.addHeader("Access-Control-Allow-Origin", this.allowOrigin);
    servletResponse.addHeader("Access-Control-Allow-Headers",
        "content-type, authorization, x-from, X-Authorization");
    servletResponse.addHeader("Access-Control-Allow-Methods", "GET,POST,PUT,DELETE,OPTIONS");

    if (!this.enableDevMessage)
      this.mapper.addMixIn(ErrorMessage.class, ErrorMessageIgnore.class);

    Writer writer = new PrintWriter(new OutputStreamWriter(response.getOutputStream(), "utf-8"));

    writer.write(this.mapper.writeValueAsString(errorMessages));
    writer.flush();
  }

  public abstract void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
      throws IOException, ServletException;
}
