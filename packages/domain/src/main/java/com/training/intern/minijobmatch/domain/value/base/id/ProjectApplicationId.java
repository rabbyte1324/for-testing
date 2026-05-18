package com.training.intern.minijobmatch.domain.value.base.id;

import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonValue;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProjectApplicationId {
  @JsonValue
  private String value;

  public static ProjectApplicationId generate() {
    return new ProjectApplicationId(UUID.randomUUID().toString());
  }
}
