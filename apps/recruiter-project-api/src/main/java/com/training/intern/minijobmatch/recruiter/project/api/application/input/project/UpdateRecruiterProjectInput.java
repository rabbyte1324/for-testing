package com.training.intern.minijobmatch.recruiter.project.api.application.input.project;

import com.training.intern.minijobmatch.domain.entity.tracking.Tracking;
import com.training.intern.minijobmatch.domain.value.base.id.RecruiterId;
import com.training.intern.minijobmatch.domain.value.base.id.ProjectId;
import com.training.intern.minijobmatch.domain.value.project.ProjectDescription;
import com.training.intern.minijobmatch.domain.value.project.ProjectRequirement;
import com.training.intern.minijobmatch.domain.value.project.ProjectTitle;
import com.training.intern.minijobmatch.recruiter.project.api.application.input.Input;
import lombok.Getter;

import java.util.Objects;

@Getter
public class UpdateRecruiterProjectInput implements Input {

  private final ProjectId projectId;

  private final RecruiterId recruiterId;

  private final ProjectTitle title;

  private final ProjectDescription description;

  private final ProjectRequirement requirement;

  private final Tracking tracking;

  public UpdateRecruiterProjectInput(ProjectId projectId, RecruiterId recruiterId,
      ProjectTitle title, ProjectDescription description, ProjectRequirement requirement,
      Tracking tracking) {
    // When init object, must check required fields not null
    if (Objects.isNull(projectId) || Objects.isNull(title) || Objects.isNull(recruiterId)
        || Objects.isNull(description) || Objects.isNull(requirement) || Objects.isNull(tracking)) {
      throw new IllegalArgumentException("All fields must be provided");
    }
    this.projectId = projectId;
    this.recruiterId = recruiterId;
    this.title = title;
    this.description = description;
    this.requirement = requirement;
    this.tracking = tracking;
  }

}
