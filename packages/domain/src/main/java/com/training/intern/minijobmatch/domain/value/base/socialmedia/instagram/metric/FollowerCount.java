package com.training.intern.minijobmatch.domain.value.base.socialmedia.instagram.metric;

import com.fasterxml.jackson.annotation.JsonValue;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FollowerCount {
  @JsonValue
  private Integer value;
}
