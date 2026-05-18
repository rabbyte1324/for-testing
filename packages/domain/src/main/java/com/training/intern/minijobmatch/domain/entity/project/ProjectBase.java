package com.training.intern.minijobmatch.domain.entity.project;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;

import com.training.intern.minijobmatch.domain.value.project.ProjectDescription;
import com.training.intern.minijobmatch.domain.value.project.ProjectRequirement;
import com.training.intern.minijobmatch.domain.value.project.ProjectStatus;
import com.training.intern.minijobmatch.domain.value.project.ProjectTitle;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@JsonIgnoreProperties(ignoreUnknown = true)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProjectBase {

  @JsonSetter("title")
  @JsonProperty("title")
  private ProjectTitle title;

  @JsonSetter("description")
  @JsonProperty("description")
  private ProjectDescription description;

  @JsonSetter("requirement")
  @JsonProperty("requirement")
  private ProjectRequirement requirement;

  @JsonSetter("status")
  @JsonProperty("status")
  private ProjectStatus status;
}
