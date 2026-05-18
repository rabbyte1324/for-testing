package com.training.intern.minijobmatch.recruiter.project.api.adapter.v4.transfer.request.project;

import java.util.List;
import java.util.Objects;

import jakarta.validation.constraints.*;
import com.training.intern.minijobmatch.domain.value.project.ProjectStatus;
import lombok.Setter;
import org.apache.commons.collections4.CollectionUtils;

@Setter
public class SearchRecruiterProjectsRequest {

  private List<Integer> status;

  @AssertTrue(message = "Invalid status request")
  private boolean isValid() {
    return CollectionUtils.isEmpty(this.status)
        || this.status.stream().noneMatch(s -> Objects.isNull(ProjectStatus.fromValue(s)));
  }

  public List<ProjectStatus> getStatus() {
    if (Objects.isNull(this.status)) {
      return List.of();
    }
    return this.status.stream().map(ProjectStatus::fromValue).toList();
  }

}
