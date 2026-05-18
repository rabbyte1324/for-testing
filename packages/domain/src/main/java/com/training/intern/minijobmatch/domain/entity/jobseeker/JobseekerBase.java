package com.training.intern.minijobmatch.domain.entity.jobseeker;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;

import com.training.intern.minijobmatch.domain.value.jobseeker.Birthday;
import com.training.intern.minijobmatch.domain.value.jobseeker.Gender;
import com.training.intern.minijobmatch.domain.value.jobseeker.JobseekerName;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@JsonIgnoreProperties(ignoreUnknown = true)
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class JobseekerBase {
  @JsonSetter("name")
  @JsonProperty("name")
  private JobseekerName name;

  @JsonSetter("gender")
  @JsonProperty("gender")
  private Gender gender;

  @JsonSetter("birthday")
  @JsonProperty("birthday")
  private Birthday birthday;
}
