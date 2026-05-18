package com.training.intern.minijobmatch.domain.collection.recruiter;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;

import com.training.intern.minijobmatch.domain.entity.recruiter.RecruiterAccount;
import com.training.intern.minijobmatch.domain.entity.recruiter.RecruiterBase;
import com.training.intern.minijobmatch.domain.value.base.datetime.CreatedAt;
import com.training.intern.minijobmatch.domain.value.base.datetime.UpdatedAt;
import com.training.intern.minijobmatch.domain.value.base.id.RecruiterId;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@JsonIgnoreProperties(ignoreUnknown = true)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Recruiter {
  @JsonSetter("recruiterId")
  @JsonProperty("recruiterId")
  private RecruiterId recruiterId;

  @JsonSetter("recruiterAccount")
  @JsonProperty("recruiterAccount")
  private RecruiterAccount recruiterAccount;

  @JsonSetter("recruiterBase")
  @JsonProperty("recruiterBase")
  private RecruiterBase recruiterBase;

  @JsonSetter("createdAt")
  @JsonProperty("createdAt")
  private CreatedAt createdAt;

  @JsonSetter("updatedAt")
  @JsonProperty("updatedAt")
  private UpdatedAt updatedAt;
}
