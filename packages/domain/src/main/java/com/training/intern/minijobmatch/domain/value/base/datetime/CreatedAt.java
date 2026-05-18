package com.training.intern.minijobmatch.domain.value.base.datetime;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonValue;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreatedAt {
  @JsonValue
  private ZonedDateTime value;

  public CreatedAt(String value) {
    if (Objects.isNull(value)) {
      return;
    }
    this.value = ZonedDateTime.parse(value, DateTimeFormatter.ISO_ZONED_DATE_TIME);
  }

}
