package com.training.intern.minijobmatch.domain.collection.jobseeker;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;

import com.training.intern.minijobmatch.domain.entity.address.Address;
import com.training.intern.minijobmatch.domain.entity.jobseeker.JobseekerAccount;
import com.training.intern.minijobmatch.domain.entity.jobseeker.JobseekerBase;
import com.training.intern.minijobmatch.domain.entity.jobseeker.socialmedia.JobseekerSocialMediaInstagramBase;
import com.training.intern.minijobmatch.domain.value.base.datetime.CreatedAt;
import com.training.intern.minijobmatch.domain.value.base.datetime.UpdatedAt;
import com.training.intern.minijobmatch.domain.value.base.id.JobseekerId;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@JsonIgnoreProperties(ignoreUnknown = true)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Jobseeker {

  @JsonSetter("jobseekerId")
  @JsonProperty("jobseekerId")
  private JobseekerId jobseekerId;

  @JsonSetter("jobseekerAccount")
  @JsonProperty("jobseekerAccount")
  private JobseekerAccount jobseekerAccount;

  @JsonSetter("jobseekerBase")
  @JsonProperty("jobseekerBase")
  private JobseekerBase jobseekerBase;

  @JsonSetter("address")
  @JsonProperty("address")
  private Address address;

  @JsonSetter("jobseekerSocialMediaInstagramBase")
  @JsonProperty("jobseekerSocialMediaInstagramBase")
  private JobseekerSocialMediaInstagramBase jobseekerSocialMediaInstagramBase;

  @JsonSetter("createdAt")
  @JsonProperty("createdAt")
  private CreatedAt createdAt;

  @JsonSetter("updatedAt")
  @JsonProperty("updatedAt")
  private UpdatedAt updatedAt;

}
