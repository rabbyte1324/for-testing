package com.training.intern.minijobmatch.recruiter.project.api.application.input.project;

import java.util.List;
import java.util.Objects;

import com.training.intern.minijobmatch.domain.entity.tracking.Tracking;
import com.training.intern.minijobmatch.domain.value.base.id.RecruiterId;
import com.training.intern.minijobmatch.domain.value.project.ProjectStatus;
import com.training.intern.minijobmatch.recruiter.project.api.application.input.Input;
import lombok.Getter;

@Getter
public class SearchRecruiterProjectsInput implements Input {

  private final RecruiterId recruiterId;

  private final List<ProjectStatus> status;

  private final Tracking tracking;

  public SearchRecruiterProjectsInput(RecruiterId recruiterId, List<ProjectStatus> status,
      Tracking tracking) {
    if (Objects.isNull(recruiterId) || Objects.isNull(status) || Objects.isNull(tracking)) {
      throw new IllegalArgumentException(
          String.format("%s not set required parameter", this.getClass().getName()));
    }
    this.recruiterId = recruiterId;
    this.status = status;
    this.tracking = tracking;
  }

}
