package com.training.intern.minijobmatch.recruiter.project.api.application.interactor.project;

import java.time.ZonedDateTime;

import com.training.intern.minijobmatch.recruiter.project.api.application.input_boundary.project.CreateRecruiterProjectCase;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.training.intern.minijobmatch.domain.collection.project.RecruiterProject;
import com.training.intern.minijobmatch.domain.entity.project.ProjectBase;
import com.training.intern.minijobmatch.domain.value.base.datetime.CreatedAt;
import com.training.intern.minijobmatch.domain.value.base.datetime.UpdatedAt;
import com.training.intern.minijobmatch.domain.value.project.ProjectStatus;
import com.training.intern.minijobmatch.recruiter.project.api.application.dai.collection.project.RecruiterProjectRepository;
import com.training.intern.minijobmatch.recruiter.project.api.application.input.project.CreateRecruiterProjectInput;
import com.training.intern.minijobmatch.recruiter.project.api.application.output.project.CreateRecruiterProjectOutput;

@Service("ApplicationCreateRecruiterProjectInteractor")
public class CreateRecruiterProjectInteractor implements CreateRecruiterProjectCase {

  private final RecruiterProjectRepository recruiterProjectRepository;

  public CreateRecruiterProjectInteractor(
      @Qualifier("DatabaseRecruiterProjectRepository") RecruiterProjectRepository recruiterProjectRepository) {
    this.recruiterProjectRepository = recruiterProjectRepository;
  }

  @Override
  @Transactional(rollbackFor = {RuntimeException.class, Throwable.class, Exception.class})
  public CreateRecruiterProjectOutput handle(CreateRecruiterProjectInput input) throws Exception {
    // [1] Build RecruiterProject to create
    RecruiterProject createRecruiterProject = new RecruiterProject();

    ProjectBase createProjectBase = new ProjectBase();
    createProjectBase.setTitle(input.getTitle());
    createProjectBase.setDescription(input.getDescription());
    createProjectBase.setRequirement(input.getRequirement());
    createProjectBase.setStatus(ProjectStatus.OPEN);

    createRecruiterProject.setProjectId(input.getProjectId());
    createRecruiterProject.setProjectBase(createProjectBase);
    createRecruiterProject.setRecruiterId(input.getRecruiterId());
    createRecruiterProject.setCreatedAt(new CreatedAt(ZonedDateTime.now()));
    createRecruiterProject.setUpdatedAt(new UpdatedAt(ZonedDateTime.now()));

    // [2] Save to repository
    this.recruiterProjectRepository.save(createRecruiterProject, input.getTracking());

    CreateRecruiterProjectOutput output = new CreateRecruiterProjectOutput(createRecruiterProject);
    return output;
  }
}
