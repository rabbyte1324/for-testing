package com.training.intern.minijobmatch.jobseeker.project.api.log;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import org.jooq.ExecuteContext;
import org.jooq.ExecuteListener;
import org.jooq.Query;
import org.jooq.Result;
import org.jooq.Select;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jdk8.Jdk8Module;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.servlet.http.HttpServletRequest;

@Component("LoggingRepositoryJooqListener")
public class LoggingRepositoryJooqListener implements ExecuteListener {
  private static final long SLOW_QUERY_THRESHOLD_MS = 500;
  private static final long serialVersionUID = -1224949813803594929L;
  private static final Logger logger = LoggerFactory.getLogger(LoggingRepositoryJooqListener.class);
  private final ObjectMapper mapper =
      new ObjectMapper().registerModule(new JavaTimeModule()).registerModule(new Jdk8Module());
  private long startTime;

  @Value("${server.header.name.tracking-id}")
  private String trackingIdHeaderName;

  private String getTrackingId() {
    ServletRequestAttributes attrs =
        (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();

    if (attrs == null)
      return null;

    HttpServletRequest request = attrs.getRequest();

    return request.getHeader(this.trackingIdHeaderName);
  }

  @Override
  public void executeStart(ExecuteContext ctx) {
    startTime = System.currentTimeMillis();
  }

  @Override
  public void fetchEnd(ExecuteContext ctx) {
    try {
      if (Optional.ofNullable(ctx).isEmpty())
        throw new IllegalArgumentException("Execute context is null.");

      String trackingId = getTrackingId();

      long duration = System.currentTimeMillis() - startTime;

      Optional<Query> query = Optional.ofNullable(ctx.query());
      Optional<Result<?>> result = Optional.ofNullable(ctx.result());

      LinkedHashMap<String, Object> payload = new LinkedHashMap<>();

      payload.put("durationMs", duration);

      result.ifPresent(e -> payload.put("rowCount", e.size()));

      payload.put("sql", query.isPresent() ? query.get().getSQL() : null);

      payload.put("binds",
          query.isPresent() ? query.get().getBindValues() : Collections.emptyList());

      if (duration <= SLOW_QUERY_THRESHOLD_MS)
        logger.info("🚀 [{}][SQL] Query executed. {}", trackingId,
            mapper.writeValueAsString(payload));

      if (duration > SLOW_QUERY_THRESHOLD_MS)
        logger.info("🐢 [{}][SQL] Slow query detected. {}", trackingId,
            mapper.writeValueAsString(payload));

    } catch (Exception e) {
      logger.warn("Failed to log jOOQ result", e);
    }
  }

  @Override
  public void executeEnd(ExecuteContext ctx) {
    try {
      if (Optional.ofNullable(ctx).isEmpty())
        throw new IllegalArgumentException("Execute context is null.");

      if (Optional.ofNullable(ctx.query()).filter(e -> e instanceof Select).isPresent())
        return;

      long duration = System.currentTimeMillis() - startTime;

      Optional<Query> query = Optional.ofNullable(ctx.query());
      Optional<Integer> rows = Optional.ofNullable(ctx.rows());

      LinkedHashMap<String, Object> payload = new LinkedHashMap<>();

      payload.put("durationMs", duration);

      rows.ifPresent(e -> payload.put("rowCount", e));

      payload.put("sql", query.isPresent() ? query.get().getSQL() : null);

      payload.put("binds",
          query.isPresent() ? query.get().getBindValues() : Collections.emptyList());

      if (duration <= SLOW_QUERY_THRESHOLD_MS)
        logger.info("🚀 [Unknown][SQL] Query executed. {}", mapper.writeValueAsString(payload));

      if (duration > SLOW_QUERY_THRESHOLD_MS)
        logger.info("🐢 [Unknown][SQL] Slow query detected. {}",
            mapper.writeValueAsString(payload));

    } catch (Exception e) {
      logger.warn("Failed to log jOOQ result", e);
    }
  }

  @Override
  public void exception(ExecuteContext ctx) {
    Throwable exception = ctx.sqlException() != null ? ctx.sqlException() : ctx.exception();
    String stackTraceAsString = null;

    if (exception != null)
      stackTraceAsString = this.convertStackTraceAsString(exception);

    logger.error("❌ [Unknown][SQL] Query execution failed. {} -> ({})", ctx.sql(),
        stackTraceAsString);
  }

  private String convertStackTraceAsString(Throwable exception) {
    try {
      StringWriter sw = new StringWriter();
      exception.printStackTrace(new PrintWriter(sw));
      String stackTrace = sw.toString();

      Map<String, Object> errorInfo = new HashMap<>();
      errorInfo.put("exception", exception.getClass().getName());
      errorInfo.put("message", exception.getMessage());
      errorInfo.put("stackTrace", stackTrace);

      ObjectMapper objectMapper = new ObjectMapper();
      return objectMapper.writeValueAsString(errorInfo);

    } catch (Exception e) {
      return "";
    }
  }
}
