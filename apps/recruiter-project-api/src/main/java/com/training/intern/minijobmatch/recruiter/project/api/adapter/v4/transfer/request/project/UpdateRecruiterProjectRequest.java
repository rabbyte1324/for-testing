package com.training.intern.minijobmatch.recruiter.project.api.adapter.v4.transfer.request.project;

import jakarta.validation.constraints.*;
import com.training.intern.minijobmatch.domain.value.base.id.ProjectId;
import com.training.intern.minijobmatch.domain.value.project.ProjectDescription;
import com.training.intern.minijobmatch.domain.value.project.ProjectRequirement;
import com.training.intern.minijobmatch.domain.value.project.ProjectTitle;

public class UpdateRecruiterProjectRequest {

  @NotBlank
  private String projectId;

  @NotBlank
  private String title;

  @NotBlank
  private String description;

  @NotBlank
  private String requirement;

  public ProjectId getProjectId() {
    return new ProjectId(projectId);
  }

  public ProjectTitle getTitle() {
    return new ProjectTitle(title);
  }

  public ProjectDescription getDescription() {
    return new ProjectDescription(description);
  }

  public ProjectRequirement getRequirement() {
    return new ProjectRequirement(requirement);
  }

}
