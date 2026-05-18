package com.training.intern.minijobmatch.recruiter.project.api.application.interactor.project;

import java.time.ZonedDateTime;
import java.util.Optional;

import com.training.intern.minijobmatch.domain.value.project.ProjectStatus;
import com.training.intern.minijobmatch.recruiter.project.api.application.input_boundary.project.UpdateRecruiterProjectCase;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jdk8.Jdk8Module;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import com.training.intern.minijobmatch.domain.collection.project.RecruiterProject;
import com.training.intern.minijobmatch.domain.value.base.datetime.UpdatedAt;
import com.training.intern.minijobmatch.recruiter.project.api.application.builder.ErrorBuilder;
import com.training.intern.minijobmatch.recruiter.project.api.application.dai.collection.project.RecruiterProjectRepository;
import com.training.intern.minijobmatch.recruiter.project.api.application.input.project.UpdateRecruiterProjectInput;
import com.training.intern.minijobmatch.recruiter.project.api.application.output.project.UpdateRecruiterProjectOutput;

@Service("ApplicationUpdateRecruiterProjectInteractor")
public class UpdateRecruiterProjectInteractor implements UpdateRecruiterProjectCase {
  private final RecruiterProjectRepository recruiterProjectRepository;
  private final ObjectMapper mapper = new ObjectMapper().registerModule(new JavaTimeModule())
      .registerModule(new Jdk8Module()).disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

  // Constructor Injection of dependencies, must use @Qualifier to specify which implementation to
  // use
  public UpdateRecruiterProjectInteractor(
      @Qualifier("DatabaseRecruiterProjectRepository") RecruiterProjectRepository recruiterProjectRepository) {
    this.recruiterProjectRepository = recruiterProjectRepository;
  }

  @Override
  // For CREATE, UPDATE, and DELETE APIs, you need to add `@Transactional` annotation here to enable
  // transactional processing.
  @Transactional(rollbackFor = {RuntimeException.class, Throwable.class, Exception.class})
  public UpdateRecruiterProjectOutput handle(
      UpdateRecruiterProjectInput updateRecruiterProjectInput) throws Exception {

    // [1]. Find existing RecruiterProject and project must OPEN status
    RecruiterProject findRecruiterProject = new RecruiterProject();
    findRecruiterProject.setProjectId(updateRecruiterProjectInput.getProjectId());
    findRecruiterProject.setRecruiterId(updateRecruiterProjectInput.getRecruiterId());
    Optional<RecruiterProject> foundRecruiterProject = this.recruiterProjectRepository
        .find(findRecruiterProject, updateRecruiterProjectInput.getTracking());
    if (foundRecruiterProject.isEmpty()) {
      throw new ErrorBuilder().status404().singleError().withDevMessage("Not found project")
          .build();
    }

    // Only OPEN projects can be updated
    if (!foundRecruiterProject.get().getProjectBase().getStatus().equals(ProjectStatus.OPEN)) {
      throw new ErrorBuilder().status400().singleError()
          .withDevMessage("Only OPEN projects can be updated").build();
    }

    // [2]. Prepare updated RecruiterProject object
    // Why deep copy foundRecruiterProject to updateRecruiterProject?
    // ===> To avoid changing the original object found in Database
    RecruiterProject updateRecruiterProject = this.mapper.readValue(
        this.mapper.writeValueAsString(foundRecruiterProject.get()), RecruiterProject.class);

    // After deep copy, update fields to be changed
    updateRecruiterProject.getProjectBase().setTitle(updateRecruiterProjectInput.getTitle());
    updateRecruiterProject.getProjectBase()
        .setDescription(updateRecruiterProjectInput.getDescription());
    updateRecruiterProject.getProjectBase()
        .setRequirement(updateRecruiterProjectInput.getRequirement());
    updateRecruiterProject.getProjectBase()
        .setStatus(foundRecruiterProject.get().getProjectBase().getStatus());
    updateRecruiterProject.setUpdatedAt(new UpdatedAt(ZonedDateTime.now()));

    // [3]. Update RecruiterProject to Database
    this.recruiterProjectRepository.update(updateRecruiterProject,
        updateRecruiterProjectInput.getTracking());

    // [4]. Prepare output and return back to controller
    UpdateRecruiterProjectOutput output = new UpdateRecruiterProjectOutput(updateRecruiterProject);
    return output;
  }
}
