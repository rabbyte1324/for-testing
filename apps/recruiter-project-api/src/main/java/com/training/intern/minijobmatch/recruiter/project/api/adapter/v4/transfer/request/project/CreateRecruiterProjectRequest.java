package com.training.intern.minijobmatch.recruiter.project.api.adapter.v4.transfer.request.project;

import jakarta.validation.constraints.NotBlank;
import com.training.intern.minijobmatch.domain.value.project.ProjectDescription;
import com.training.intern.minijobmatch.domain.value.project.ProjectRequirement;
import com.training.intern.minijobmatch.domain.value.project.ProjectTitle;

public class CreateRecruiterProjectRequest {

  @NotBlank
  private String title;

  @NotBlank
  private String description;

  @NotBlank
  private String requirement;

  public ProjectTitle getTitle() {
    return new ProjectTitle(this.title);
  }

  public ProjectDescription getDescription() {
    return new ProjectDescription(this.description);
  }

  public ProjectRequirement getRequirement() {
    return new ProjectRequirement(this.requirement);
  }
}
