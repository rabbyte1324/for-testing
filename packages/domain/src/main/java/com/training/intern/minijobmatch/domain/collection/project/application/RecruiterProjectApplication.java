package com.training.intern.minijobmatch.domain.collection.project.application;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;

import com.training.intern.minijobmatch.domain.entity.project.application.ProjectApplicationBase;
import com.training.intern.minijobmatch.domain.value.base.datetime.CreatedAt;
import com.training.intern.minijobmatch.domain.value.base.datetime.UpdatedAt;
import com.training.intern.minijobmatch.domain.value.base.id.RecruiterId;
import com.training.intern.minijobmatch.domain.value.base.id.JobseekerId;
import com.training.intern.minijobmatch.domain.value.base.id.ProjectApplicationId;
import com.training.intern.minijobmatch.domain.value.base.id.ProjectId;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@JsonIgnoreProperties(ignoreUnknown = true)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RecruiterProjectApplication {

  @JsonSetter("projectApplicationId")
  @JsonProperty("projectApplicationId")
  private ProjectApplicationId projectApplicationId;

  @JsonSetter("projectId")
  @JsonProperty("projectId")
  private ProjectId projectId;

  @JsonSetter("recruiterId")
  @JsonProperty("recruiterId")
  private RecruiterId recruiterId;

  @JsonSetter("jobseekerId")
  @JsonProperty("jobseekerId")
  private JobseekerId jobseekerId;

  @JsonSetter("projectApplicationBase")
  @JsonProperty("projectApplicationBase")
  private ProjectApplicationBase projectApplicationBase;

  @JsonSetter("createdAt")
  @JsonProperty("createdAt")
  private CreatedAt createdAt;

  @JsonSetter("updatedAt")
  @JsonProperty("updatedAt")
  private UpdatedAt updatedAt;
}
