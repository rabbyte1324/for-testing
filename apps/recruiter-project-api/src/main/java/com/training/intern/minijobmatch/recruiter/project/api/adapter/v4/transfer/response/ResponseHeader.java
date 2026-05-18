package com.training.intern.minijobmatch.recruiter.project.api.adapter.v4.transfer.response;

import org.springframework.http.HttpHeaders;

public interface ResponseHeader {
  public HttpHeaders getHeader();

  public HttpHeaders postHeader();

  public HttpHeaders putHeader();

  public HttpHeaders deleteHeader();

  public HttpHeaders patchHeader();

  public HttpHeaders fullHeader();
}
