package com.training.intern.minijobmatch.recruiter.project.api.application.output.project;

import com.training.intern.minijobmatch.domain.collection.project.RecruiterProject;
import com.training.intern.minijobmatch.recruiter.project.api.application.output.Output;
import lombok.Getter;

import java.util.List;
import java.util.Objects;

@Getter
public class SearchRecruiterProjectsOutput implements Output {

  private final Long total;

  private final List<RecruiterProject> items;

  public SearchRecruiterProjectsOutput(Long total, List<RecruiterProject> items) {
    if (Objects.isNull(total) || Objects.isNull(items)) {
      throw new IllegalArgumentException("All fields must not be null");
    }
    this.total = total;
    this.items = items;
  }
}
