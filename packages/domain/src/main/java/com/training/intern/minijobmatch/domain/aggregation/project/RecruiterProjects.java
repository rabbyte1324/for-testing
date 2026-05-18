package com.training.intern.minijobmatch.domain.aggregation.project;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;

import com.training.intern.minijobmatch.domain.collection.project.RecruiterProject;
import com.training.intern.minijobmatch.domain.value.base.id.RecruiterId;
import com.training.intern.minijobmatch.domain.value.project.ProjectStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RecruiterProjects {
  // ------------ Field for search criteria ------------
  private RecruiterId recruiterId;

  private List<ProjectStatus> status;

  // ------------ Field for result ------------
  @JsonSetter("total")
  @JsonProperty("total")
  private Long total;

  @JsonSetter("items")
  @JsonProperty("items")
  private List<RecruiterProject> items;

}
