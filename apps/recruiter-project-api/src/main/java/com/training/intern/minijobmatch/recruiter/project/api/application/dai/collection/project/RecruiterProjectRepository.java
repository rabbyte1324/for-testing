package com.training.intern.minijobmatch.recruiter.project.api.application.dai.collection.project;

import com.training.intern.minijobmatch.domain.aggregation.project.RecruiterProjects;
import com.training.intern.minijobmatch.domain.collection.project.RecruiterProject;
import com.training.intern.minijobmatch.domain.entity.tracking.Tracking;
import com.training.intern.minijobmatch.domain.value.base.pagination.Pagination;

import java.util.Optional;

public interface RecruiterProjectRepository {

  /**
   * Save a new RecruiterProject to the repository.
   *
   * @param recruiterProject The RecruiterProject to be saved.
   * @param tracking Tracking information for auditing purposes.
   * @throws Exception If an error occurs during the save operation.
   */
  void save(RecruiterProject recruiterProject, Tracking tracking) throws Exception;

  /**
   * Update an existing RecruiterProject in the repository.
   *
   * @param recruiterProject The RecruiterProject to be updated.
   * @param tracking Tracking information for auditing purposes.
   * @throws Exception If an error occurs during the update operation.
   */
  void update(RecruiterProject recruiterProject, Tracking tracking) throws Exception;

  /**
   * Find an RecruiterProject in the repository.
   *
   * @param recruiterProject The RecruiterProject to be found (typically contains search criteria).
   * @param tracking Tracking information for auditing purposes.
   * @return An Optional containing the found RecruiterProject, or empty if not found.
   * @throws Exception If an error occurs during the find operation.
   */
  Optional<RecruiterProject> find(RecruiterProject recruiterProject, Tracking tracking)
      throws Exception;

  /**
   * Search for RecruiterProjects based on specified criteria and pagination.
   *
   * @param recruiterProjects Search criteria encapsulated in an RecruiterProjects object.
   * @param pagination Pagination details for the search results.
   * @param tracking Tracking information for auditing purposes.
   * @return An RecruiterProjects object containing the search results and total count.
   * @throws Exception If an error occurs during the search operation.
   */
  RecruiterProjects search(RecruiterProjects recruiterProjects, Pagination pagination,
      Tracking tracking) throws Exception;

}
