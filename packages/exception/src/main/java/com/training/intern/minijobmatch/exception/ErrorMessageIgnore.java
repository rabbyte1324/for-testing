package com.training.intern.minijobmatch.exception;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Getter;

@Getter
public class ErrorMessageIgnore {

  @JsonIgnore
  private String devMessage;

  @JsonIgnore
  private String devInfo;

}
