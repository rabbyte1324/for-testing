package com.training.intern.minijobmatch.exception;

import org.springframework.validation.ObjectError;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ErrorMessage {
  @JsonProperty("status")
  @JsonSetter("status")
  private Integer status = 500;

  @JsonProperty("code")
  @JsonSetter("code")
  private String code = "000";

  @JsonProperty("userMessage")
  @JsonSetter("userMessage")
  private String userMessage = "";

  @JsonProperty("devMessage")
  @JsonSetter("devMessage")
  private String devMessage = "";

  @JsonProperty("devInfo")
  @JsonSetter("devInfo")
  private String devInfo = "";

  public ErrorMessage() {}

  public ErrorMessage(ObjectError error) {
    this.status = 400;
    this.userMessage = error.getDefaultMessage();
    this.devMessage = error.getDefaultMessage();
    this.devInfo = "https://spring.io/guides/gs/validating-form-input/";
  }
}
