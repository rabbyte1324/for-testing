package com.training.intern.minijobmatch.recruiter.project.api.adapter.v4.transfer.response;

import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;

@Component("WebV4TransferResponseHeader")
public class Header implements ResponseHeader {
  /**
   * HTTP Header / GET (+OPTIONS) Method
   *
   * @return HttpHeaders
   */
  @Override
  public HttpHeaders getHeader() {
    // ヘッダー作成
    HttpHeaders headers = new HttpHeaders();
    headers.add("access-control-allow-origin", "*");
    headers.add("access-control-allow-methods", "GET,OPTIONS");
    headers.add("access-control-allow-headers",
        "authorization,content-type,x-from,x-authorization,x-user-id,x-user-type,x-organization-id,x-tracking-id");
    headers.add("expires", "Mon, 26 Jul 1997 05:00:00 GMT");
    headers.add("cache-control", "no-cache=\"set-cookie\"");
    headers.add("content-type", "application/json; charset=utf-8");
    headers.add("x-content-type-options", "nosniff");
    headers.add("x-robots-tag", "noindex, nofollow");
    return headers;
  }

  /**
   * HTTP Header / POST (+OPTIONS) Method
   *
   * @return HttpHeaders
   */
  @Override
  public HttpHeaders postHeader() {
    HttpHeaders headers = new HttpHeaders();
    headers.add("access-control-allow-origin", "*");
    headers.add("access-control-allow-methods", "POST,OPTIONS");
    headers.add("access-control-allow-headers",
        "authorization,content-type,x-from,x-authorization,x-user-id,x-user-type,x-organization-id,x-tracking-id");
    headers.add("expires", "Mon, 26 Jul 1997 05:00:00 GMT");
    headers.add("cache-control", "no-cache=\"set-cookie\"");
    headers.add("content-type", "application/json; charset=utf-8");
    headers.add("x-content-type-options", "nosniff");
    headers.add("x-robots-tag", "noindex, nofollow");
    return headers;
  }

  /**
   * HTTP Header / PUT (+OPTIONS) Method
   *
   * @return HttpHeaders
   */
  @Override
  public HttpHeaders putHeader() {
    HttpHeaders headers = new HttpHeaders();
    headers.add("access-control-allow-origin", "*");
    headers.add("access-control-allow-methods", "PUT,OPTIONS");
    headers.add("access-control-allow-headers",
        "authorization,content-type,x-from,x-authorization,x-user-id,x-user-type,x-organization-id,x-tracking-id");
    headers.add("expires", "Mon, 26 Jul 1997 05:00:00 GMT");
    headers.add("cache-control", "no-cache=\"set-cookie\"");
    headers.add("content-type", "application/json; charset=utf-8");
    headers.add("x-content-type-options", "nosniff");
    headers.add("x-robots-tag", "noindex, nofollow");
    return headers;
  }

  /**
   * HTTP Header / DELETE (+OPTIONS) Method
   *
   * @return HttpHeaders
   */
  @Override
  public HttpHeaders deleteHeader() {
    HttpHeaders headers = new HttpHeaders();
    headers.add("access-control-allow-origin", "*");
    headers.add("access-control-allow-methods", "DELETE,OPTIONS");
    headers.add("access-control-allow-headers",
        "authorization,content-type,x-from,x-authorization,x-user-id,x-user-type,x-organization-id,x-tracking-id");
    headers.add("expires", "Mon, 26 Jul 1997 05:00:00 GMT");
    headers.add("cache-control", "no-cache=\"set-cookie\"");
    headers.add("content-type", "application/json; charset=utf-8");
    headers.add("x-content-type-options", "nosniff");
    headers.add("x-robots-tag", "noindex, nofollow");
    return headers;
  }

  /**
   * HTTP Header / PATCH (+OPTIONS) Method
   *
   * @return HttpHeaders
   */
  @Override
  public HttpHeaders patchHeader() {
    HttpHeaders headers = new HttpHeaders();
    headers.add("access-control-allow-origin", "*");
    headers.add("access-control-allow-methods", "PATCH,OPTIONS");
    headers.add("access-control-allow-headers",
        "authorization,content-type,x-from,x-authorization,x-user-id,x-user-type,x-organization-id,x-tracking-id");
    headers.add("expires", "Mon, 26 Jul 1997 05:00:00 GMT");
    headers.add("cache-control", "no-cache=\"set-cookie\"");
    headers.add("content-type", "application/json; charset=utf-8");
    headers.add("x-content-type-options", "nosniff");
    headers.add("x-robots-tag", "noindex, nofollow");
    return headers;
  }

  /**
   * HTTP Header / GET,POST,PUT,DELETE (+OPTIONS) Method
   *
   * @return HttpHeaders
   */
  @Override
  public HttpHeaders fullHeader() {
    HttpHeaders headers = new HttpHeaders();
    headers.add("access-control-allow-origin", "*");
    headers.add("access-control-allow-methods", "GET,POST,PUT,PATCH,DELETE,OPTIONS");
    headers.add("access-control-allow-headers",
        "authorization,content-type,x-from,x-authorization,x-user-id,x-user-type,x-organization-id,x-tracking-id");
    headers.add("expires", "Mon, 26 Jul 1997 05:00:00 GMT");
    headers.add("cache-control", "no-cache=\"set-cookie\"");
    headers.add("content-type", "application/json; charset=utf-8");
    headers.add("x-content-type-options", "nosniff");
    headers.add("x-robots-tag", "noindex, nofollow");
    return headers;
  }
}
