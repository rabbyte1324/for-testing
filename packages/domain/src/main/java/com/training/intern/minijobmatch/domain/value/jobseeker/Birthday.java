package com.training.intern.minijobmatch.domain.value.jobseeker;

import java.time.LocalDate;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonValue;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Birthday {
  @JsonValue
  private LocalDate value;

  public Birthday(String value) throws Exception {
    try {
      if (Objects.isNull(value))
        return;
      this.value = LocalDate.parse(value);
    } catch (Exception e) {
      throw new Exception(String.format("%s :: invalid birthday string format -> %s",
          this.getClass().getSimpleName(), value));
    }
  }

  @Override
  public String toString() {
    return String.valueOf(this.value);
  }

}
