package com.training.intern.minijobmatch.recruiter.project.api.application.output.project;

import com.training.intern.minijobmatch.domain.collection.project.RecruiterProject;
import com.training.intern.minijobmatch.recruiter.project.api.application.output.Output;
import lombok.Getter;

import java.util.Objects;

@Getter
public class UpdateRecruiterProjectOutput implements Output {

  private final RecruiterProject item;

  public UpdateRecruiterProjectOutput(RecruiterProject recruiterProject) {
    if (Objects.isNull(recruiterProject)) {
      throw new IllegalArgumentException("RecruiterProject must not be null");
    }
    this.item = recruiterProject;
  }

}
