package com.training.intern.minijobmatch.domain.value.base.socialmedia.instagram;

import com.fasterxml.jackson.annotation.JsonValue;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SnsLink {
  @JsonValue
  private String value;
}
