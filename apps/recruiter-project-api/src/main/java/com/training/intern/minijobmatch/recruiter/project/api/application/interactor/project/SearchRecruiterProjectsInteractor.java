package com.training.intern.minijobmatch.recruiter.project.api.application.interactor.project;

import com.training.intern.minijobmatch.recruiter.project.api.application.input_boundary.project.SearchRecruiterProjectsCase;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.training.intern.minijobmatch.domain.aggregation.project.RecruiterProjects;
import com.training.intern.minijobmatch.domain.value.base.pagination.Pagination;
import com.training.intern.minijobmatch.recruiter.project.api.application.dai.collection.project.RecruiterProjectRepository;
import com.training.intern.minijobmatch.recruiter.project.api.application.input.project.SearchRecruiterProjectsInput;
import com.training.intern.minijobmatch.recruiter.project.api.application.output.project.SearchRecruiterProjectsOutput;

@Service("ApplicationSearchRecruiterProjectsInteractor")
public class SearchRecruiterProjectsInteractor implements SearchRecruiterProjectsCase {

  private final RecruiterProjectRepository recruiterProjectRepository;

  public SearchRecruiterProjectsInteractor(
      @Qualifier("DatabaseRecruiterProjectRepository") RecruiterProjectRepository recruiterProjectRepository) {
    this.recruiterProjectRepository = recruiterProjectRepository;
  }

  @Override
  public SearchRecruiterProjectsOutput handle(SearchRecruiterProjectsInput input) throws Exception {
    // [1] Build RecruiterProjects object for search criteria
    RecruiterProjects searchRecruiterProjects = new RecruiterProjects();
    searchRecruiterProjects.setRecruiterId(input.getRecruiterId());
    searchRecruiterProjects.setStatus(input.getStatus());

    // [2] Call repository to search RecruiterProjects
    RecruiterProjects foundRecruiterProjects = this.recruiterProjectRepository
        .search(searchRecruiterProjects, new Pagination(), input.getTracking());

    // [3] Build output
    SearchRecruiterProjectsOutput output = new SearchRecruiterProjectsOutput(
        foundRecruiterProjects.getTotal(), foundRecruiterProjects.getItems());
    return output;
  }
}
