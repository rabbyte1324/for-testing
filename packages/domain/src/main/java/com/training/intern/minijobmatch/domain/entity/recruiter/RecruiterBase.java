package com.training.intern.minijobmatch.domain.entity.recruiter;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;

import com.training.intern.minijobmatch.domain.value.recruiter.CompanyName;
import com.training.intern.minijobmatch.domain.value.recruiter.RepresentationName;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@JsonIgnoreProperties(ignoreUnknown = true)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RecruiterBase {

  @JsonSetter("companyName")
  @JsonProperty("companyName")
  private CompanyName companyName;

  @JsonSetter("representationName")
  @JsonProperty("representationName")
  private RepresentationName representationName;
}
