package com.training.intern.minijobmatch.domain.entity.jobseeker;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;

import com.training.intern.minijobmatch.domain.value.base.account.Email;
import com.training.intern.minijobmatch.domain.value.base.account.Phone;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@JsonIgnoreProperties(ignoreUnknown = true)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class JobseekerAccount {

  @JsonSetter("email")
  @JsonProperty("email")
  private Email email;

  @JsonSetter("phone")
  @JsonProperty("phone")
  private Phone phone;
}
