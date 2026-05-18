package com.training.intern.minijobmatch.exception;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ErrorMessages {
  @JsonProperty("errors")
  @JsonSetter("errors")
  private List<ErrorMessage> errors;

  public ErrorMessages() {
    this.setErrors(new ArrayList<ErrorMessage>());
  }

  public void add(ErrorMessage errorMessage) {
    this.errors.add(errorMessage);
  }
}
