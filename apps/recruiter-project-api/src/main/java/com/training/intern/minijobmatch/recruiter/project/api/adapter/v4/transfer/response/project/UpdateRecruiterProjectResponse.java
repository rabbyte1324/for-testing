package com.training.intern.minijobmatch.recruiter.project.api.adapter.v4.transfer.response.project;

import java.time.ZonedDateTime;
import java.util.Objects;
import java.util.Optional;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;

import com.training.intern.minijobmatch.domain.collection.project.RecruiterProject;
import com.training.intern.minijobmatch.domain.entity.project.ProjectBase;
import com.training.intern.minijobmatch.domain.value.base.datetime.CreatedAt;
import com.training.intern.minijobmatch.domain.value.base.datetime.UpdatedAt;
import com.training.intern.minijobmatch.domain.value.base.id.RecruiterId;
import com.training.intern.minijobmatch.domain.value.base.id.ProjectId;
import com.training.intern.minijobmatch.domain.value.project.ProjectDescription;
import com.training.intern.minijobmatch.domain.value.project.ProjectRequirement;
import com.training.intern.minijobmatch.domain.value.project.ProjectStatus;
import com.training.intern.minijobmatch.domain.value.project.ProjectTitle;

@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateRecruiterProjectResponse {

  @JsonSetter("projectId")
  @JsonProperty("projectId")
  private String projectId;

  @JsonSetter("recruiterId")
  @JsonProperty("recruiterId")
  private String recruiterId;

  @JsonSetter("title")
  @JsonProperty("title")
  private String title;

  @JsonSetter("description")
  @JsonProperty("description")
  private String description;

  @JsonSetter("requirement")
  @JsonProperty("requirement")
  private String requirement;

  @JsonSetter("status")
  @JsonProperty("status")
  private Integer status;

  @JsonSetter("createdAt")
  @JsonProperty("createdAt")
  @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ssXXX", timezone = "Asia/Tokyo")
  private ZonedDateTime createdAt;

  @JsonSetter("updatedAt")
  @JsonProperty("updatedAt")
  @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ssXXX", timezone = "Asia/Tokyo")
  private ZonedDateTime updatedAt;

  @JsonCreator
  public UpdateRecruiterProjectResponse(RecruiterProject project) {
    Objects.requireNonNull(project, "RecruiterProject must not be null");
    Objects.requireNonNull(project.getProjectBase(), "ProjectBase must not be null");

    ProjectBase base = project.getProjectBase();

    this.projectId =
        Optional.ofNullable(project.getProjectId()).map(ProjectId::getValue).orElse(null);
    this.recruiterId =
        Optional.ofNullable(project.getRecruiterId()).map(RecruiterId::getValue).orElse(null);
    this.title = Optional.ofNullable(base.getTitle()).map(ProjectTitle::getValue).orElse(null);
    this.description =
        Optional.ofNullable(base.getDescription()).map(ProjectDescription::getValue).orElse(null);
    this.requirement =
        Optional.ofNullable(base.getRequirement()).map(ProjectRequirement::getValue).orElse(null);
    this.status = Optional.ofNullable(base.getStatus()).map(ProjectStatus::getValue).orElse(null);
    this.createdAt =
        Optional.ofNullable(project.getCreatedAt()).map(CreatedAt::getValue).orElse(null);
    this.updatedAt =
        Optional.ofNullable(project.getUpdatedAt()).map(UpdatedAt::getValue).orElse(null);
  }
}
