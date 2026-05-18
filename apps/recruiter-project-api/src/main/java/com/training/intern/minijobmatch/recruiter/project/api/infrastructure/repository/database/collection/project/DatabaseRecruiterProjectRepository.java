package com.training.intern.minijobmatch.recruiter.project.api.infrastructure.repository.database.collection.project;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

import com.training.intern.minijobmatch.domain.aggregation.project.RecruiterProjects;
import com.training.intern.minijobmatch.domain.collection.project.RecruiterProject;
import com.training.intern.minijobmatch.domain.entity.tracking.Tracking;
import com.training.intern.minijobmatch.domain.value.base.pagination.Pagination;
import com.training.intern.minijobmatch.recruiter.project.api.application.dai.collection.project.RecruiterProjectRepository;
import com.training.intern.minijobmatch.recruiter.project.api.infrastructure.repository.database.dsl.collection.project.DatabaseDslRecruiterProjectRepository;

@Repository("DatabaseRecruiterProjectRepository")
public class DatabaseRecruiterProjectRepository implements RecruiterProjectRepository {
  private final DatabaseDslRecruiterProjectRepository databaseDslRecruiterProjectRepository;

  public DatabaseRecruiterProjectRepository(
      @Qualifier("DatabaseDslRecruiterProjectRepository") DatabaseDslRecruiterProjectRepository databaseDslRecruiterProjectRepository) {
    this.databaseDslRecruiterProjectRepository = databaseDslRecruiterProjectRepository;
  }

  @Override
  public void save(RecruiterProject recruiterProject, Tracking tracking) throws Exception {
    this.databaseDslRecruiterProjectRepository.save(recruiterProject);
  }

  @Override
  public void update(RecruiterProject recruiterProject, Tracking tracking) throws Exception {
    this.databaseDslRecruiterProjectRepository.update(recruiterProject);
  }

  @Override
  public Optional<RecruiterProject> find(RecruiterProject recruiterProject, Tracking tracking)
      throws Exception {
    return Optional.ofNullable(this.databaseDslRecruiterProjectRepository.find(recruiterProject));
  }

  @Override
  public RecruiterProjects search(RecruiterProjects recruiterProjects, Pagination pagination,
      Tracking tracking) throws Exception {
    Long total = this.databaseDslRecruiterProjectRepository.searchCount(recruiterProjects);
    if (total == 0) {
      recruiterProjects.setTotal(0L);
      recruiterProjects.setItems(List.of());
      return recruiterProjects;
    }

    List<RecruiterProject> items =
        this.databaseDslRecruiterProjectRepository.search(recruiterProjects, pagination);
    recruiterProjects.setTotal(total);
    recruiterProjects.setItems(items);
    return recruiterProjects;
  }

}
