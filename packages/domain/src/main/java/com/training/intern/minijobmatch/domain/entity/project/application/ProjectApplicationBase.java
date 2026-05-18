package com.training.intern.minijobmatch.domain.entity.project.application;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;

import com.training.intern.minijobmatch.domain.value.project.application.ProjectApplicationMessage;
import com.training.intern.minijobmatch.domain.value.project.application.ProjectApplicationStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@JsonIgnoreProperties(ignoreUnknown = true)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProjectApplicationBase {

  @JsonSetter("message")
  @JsonProperty("message")
  private ProjectApplicationMessage message;

  @JsonSetter("status")
  @JsonProperty("status")
  private ProjectApplicationStatus status;

}
