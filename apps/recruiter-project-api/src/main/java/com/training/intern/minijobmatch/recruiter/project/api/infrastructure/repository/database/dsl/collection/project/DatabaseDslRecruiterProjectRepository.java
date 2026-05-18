package com.training.intern.minijobmatch.recruiter.project.api.infrastructure.repository.database.dsl.collection.project;

import org.apache.commons.collections4.CollectionUtils;
import org.jooq.*;
import org.jooq.Record;
import org.jooq.types.UByte;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

import com.training.intern.minijobmatch.domain.aggregation.project.RecruiterProjects;
import com.training.intern.minijobmatch.domain.collection.project.RecruiterProject;
import com.training.intern.minijobmatch.domain.entity.project.ProjectBase;
import com.training.intern.minijobmatch.domain.value.base.datetime.CreatedAt;
import com.training.intern.minijobmatch.domain.value.base.datetime.UpdatedAt;
import com.training.intern.minijobmatch.domain.value.base.id.RecruiterId;
import com.training.intern.minijobmatch.domain.value.base.id.ProjectId;
import com.training.intern.minijobmatch.domain.value.base.pagination.Pagination;
import com.training.intern.minijobmatch.domain.value.project.ProjectDescription;
import com.training.intern.minijobmatch.domain.value.project.ProjectRequirement;
import com.training.intern.minijobmatch.domain.value.project.ProjectStatus;
import com.training.intern.minijobmatch.domain.value.project.ProjectTitle;
import com.training.intern.minijobmatch.infrastructure.repository.database.dsl.DatabaseDslBaseRepository;
import static com.training.intern.minijobmatch.infrastructure.repository.database.jooq.minijobmatch.tables.Project.*;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository("DatabaseDslRecruiterProjectRepository")
public class DatabaseDslRecruiterProjectRepository extends DatabaseDslBaseRepository {

  private final DSLContext dslContextWriter;

  private final DSLContext dslContextReader;

  public DatabaseDslRecruiterProjectRepository(
      @Qualifier("minijobmatchDslContextWriter") DSLContext dslContextWriter,
      @Qualifier("minijobmatchDslContextReader") DSLContext dslContextReader) {
    this.dslContextWriter = dslContextWriter;
    this.dslContextReader = dslContextReader;
  }

  /**
   * Saves the RecruiterProject to the database.
   *
   * @param recruiterProject The RecruiterProject to save.
   */
  public void save(RecruiterProject recruiterProject) {
    // [1] Verify required non-null values
    this.requireNonNullValues(recruiterProject.getProjectId(), recruiterProject.getRecruiterId(),
        recruiterProject.getProjectBase().getTitle(),
        recruiterProject.getProjectBase().getDescription(),
        recruiterProject.getProjectBase().getStatus(),
        recruiterProject.getProjectBase().getRequirement());

    // [2] Execute upsert query
    this.dslContextWriter.insertInto(PROJECT)
        .set(PROJECT.TITLE, recruiterProject.getProjectBase().getTitle().getValue())
        .set(PROJECT.DESCRIPTION, recruiterProject.getProjectBase().getDescription().getValue())
        .set(PROJECT.REQUIREMENT, recruiterProject.getProjectBase().getRequirement().getValue())
        .set(PROJECT.STATUS,
            UByte.valueOf(recruiterProject.getProjectBase().getStatus().getValue()).byteValue())
        .set(PROJECT.RECRUITER_ID, recruiterProject.getRecruiterId().getValue())
        .set(PROJECT.PROJECT_ID, recruiterProject.getProjectId().getValue())
        .set(PROJECT.CREATED_AT, recruiterProject.getCreatedAt().getValue().toLocalDateTime())
        .set(PROJECT.UPDATED_AT, recruiterProject.getUpdatedAt().getValue().toLocalDateTime())
        // On duplicate key
        .onDuplicateKeyUpdate()
        .set(PROJECT.TITLE, recruiterProject.getProjectBase().getTitle().getValue())
        .set(PROJECT.DESCRIPTION, recruiterProject.getProjectBase().getDescription().getValue())
        .set(PROJECT.REQUIREMENT, recruiterProject.getProjectBase().getRequirement().getValue())
        .set(PROJECT.STATUS,
            UByte.valueOf(recruiterProject.getProjectBase().getStatus().getValue()).byteValue())
        .set(PROJECT.UPDATED_AT, recruiterProject.getUpdatedAt().getValue().toLocalDateTime())
        .execute();
  }

  /**
   * Update RecruiterProject
   *
   * @param recruiterProject The RecruiterProject for search
   */
  public void update(RecruiterProject recruiterProject) {
    // Verify required non-null values
    this.requireNonNullValues(recruiterProject.getProjectId(), recruiterProject.getRecruiterId(),
        recruiterProject.getProjectBase().getTitle(),
        recruiterProject.getProjectBase().getDescription(),
        recruiterProject.getProjectBase().getStatus(),
        recruiterProject.getProjectBase().getRequirement());

    this.dslContextWriter.update(PROJECT)
        .set(PROJECT.TITLE, recruiterProject.getProjectBase().getTitle().getValue())
        .set(PROJECT.DESCRIPTION, recruiterProject.getProjectBase().getDescription().getValue())
        .set(PROJECT.REQUIREMENT, recruiterProject.getProjectBase().getRequirement().getValue())
        .set(PROJECT.STATUS,
            UByte.valueOf(recruiterProject.getProjectBase().getStatus().getValue()).byteValue())
        .set(PROJECT.UPDATED_AT, recruiterProject.getUpdatedAt().getValue().toLocalDateTime())
        .where(PROJECT.PROJECT_ID.eq(recruiterProject.getProjectId().getValue()))
        .and(PROJECT.RECRUITER_ID.eq(recruiterProject.getRecruiterId().getValue())).execute();
  }

  /**
   * Find RecruiterProject
   *
   * @param recruiterProject The RecruiterProject for find
   * @return RecruiterProject
   */
  public RecruiterProject find(RecruiterProject recruiterProject) {
    // Verify required non-null values
    this.requireNonNullValues(recruiterProject.getProjectId(), recruiterProject.getRecruiterId());

    // Make condition
    List<Condition> conditions = this.getFindConditions(recruiterProject);

    // Execute find query
    return this.dslContextReader.select(this.getFindFields()).from(PROJECT).where(conditions)
        .fetchOne(DatabaseDslRecruiterProjectRepository::mapToDomain);
  }

  /**
   * Search RecruiterProject
   *
   * @param recruiterProjects The RecruiterProjects for search
   * @param pagination the pagination
   * @return List<RecruiterProject> list
   */
  public List<RecruiterProject> search(RecruiterProjects recruiterProjects, Pagination pagination) {
    // [1] Verify required non-null values
    this.requireNonNullValues(recruiterProjects.getRecruiterId());

    // [2] Make condition
    List<Condition> conditions = this.getSearchConditions(recruiterProjects);

    // [3] Execute search query and fetch records
    Result<Record> fetchedRecords = this.dslContextReader.select(this.getSearchFields())
        .from(PROJECT).where(conditions).fetch();

    return fetchedRecords.stream().map(DatabaseDslRecruiterProjectRepository::mapToDomain)
        .collect(Collectors.toList());
  }

  /**
   * Search RecruiterProject count
   *
   * @param recruiterProjects The RecruiterProjects for search
   * @return Long count
   */
  public Long searchCount(RecruiterProjects recruiterProjects) {
    // [1] Verify required non-null values
    this.requireNonNullValues(recruiterProjects.getRecruiterId());

    // [2] Make condition
    List<Condition> conditions = this.getSearchConditions(recruiterProjects);

    // [3] Execute count query
    return this.dslContextReader.selectCount().from(PROJECT).where(conditions).fetchOne(0,
        Long.class);
  }

  /**
   * Gets the fields to be selected in the search query.
   *
   * @return A list of fields to be selected.
   */
  private List<Field<?>> getSearchFields() {
    return List.of(
    // @formatter:off
        PROJECT.PROJECT_ID.as("projectId"),
        PROJECT.RECRUITER_ID.as("recruiterId"),
        PROJECT.TITLE.as("projectTitle"),
        PROJECT.DESCRIPTION.as("projectDescription"),
        PROJECT.REQUIREMENT.as("projectRequirement"),
        PROJECT.STATUS.as("projectStatus"),
        PROJECT.CREATED_AT.as("projectCreatedAt"),
        PROJECT.UPDATED_AT.as("projectUpdatedAt")
      // @formatter:on
    );
  }

  /**
   * Constructs search conditions based on the provided criteria.
   *
   * @param recruiterProjects The criteria for searching projects.
   * @return A list of conditions for the search query.
   */
  private List<Condition> getSearchConditions(RecruiterProjects recruiterProjects) {
    List<Condition> conditions = new ArrayList<>();
    // Required conditions 1: recruiterId
    conditions.add(PROJECT.RECRUITER_ID.eq(recruiterProjects.getRecruiterId().getValue()));

    // Optional conditions 1: status
    if (CollectionUtils.isNotEmpty(recruiterProjects.getStatus())) {
      conditions.add(PROJECT.STATUS.in(recruiterProjects.getStatus().stream()
          .map(s -> UByte.valueOf(s.getValue()).byteValue()).toList()));
    }

    return conditions;
  }

  /**
   * Gets the fields to be selected in the find query.
   *
   * @return A list of fields to be selected.
   */
  private List<Field<?>> getFindFields() {
    return List.of(
    // @formatter:off
        PROJECT.PROJECT_ID.as("projectId"),
        PROJECT.RECRUITER_ID.as("recruiterId"),
        PROJECT.TITLE.as("projectTitle"),
        PROJECT.DESCRIPTION.as("projectDescription"),
        PROJECT.REQUIREMENT.as("projectRequirement"),
        PROJECT.STATUS.as("projectStatus"),
        PROJECT.CREATED_AT.as("projectCreatedAt"),
        PROJECT.UPDATED_AT.as("projectUpdatedAt")
      // @formatter:on
    );
  }

  /**
   * Constructs find conditions based on the provided criteria.
   *
   * @param recruiterProject The criteria for finding a project.
   * @return A list of conditions for the find query.
   */
  private List<Condition> getFindConditions(RecruiterProject recruiterProject) {
    List<Condition> conditions = new ArrayList<>();
    // Required conditions 1: recruiterId
    conditions.add(PROJECT.RECRUITER_ID.eq(recruiterProject.getRecruiterId().getValue()));

    // Required conditions 2: projectId
    conditions.add(PROJECT.PROJECT_ID.eq(recruiterProject.getProjectId().getValue()));

    return conditions;
  }

  /**
   * Maps a database record to an RecruiterProject domain object.
   *
   * @param record The database record to be mapped.
   * @return The mapped RecruiterProject domain object.
   */
  private static RecruiterProject mapToDomain(Record record) {
    RecruiterProject recruiterProject = new RecruiterProject();
    ProjectBase recruiterProjectBase = new ProjectBase();
    // Build project base
    Optional.ofNullable(record.get("projectTitle", String.class)).map(ProjectTitle::new)
        .ifPresent(recruiterProjectBase::setTitle);
    Optional.ofNullable(record.get("projectDescription", String.class)).map(ProjectDescription::new)
        .ifPresent(recruiterProjectBase::setDescription);
    Optional.ofNullable(record.get("projectRequirement", String.class)).map(ProjectRequirement::new)
        .ifPresent(recruiterProjectBase::setRequirement);
    Optional.ofNullable(record.get("projectStatus", Integer.class)).map(ProjectStatus::fromValue)
        .ifPresent(recruiterProjectBase::setStatus);
    recruiterProject.setProjectBase(recruiterProjectBase);

    // Build recruiter project
    Optional.ofNullable(record.get("projectId", String.class)).map(ProjectId::new)
        .ifPresent(recruiterProject::setProjectId);
    Optional.ofNullable(record.get("recruiterId", String.class)).map(RecruiterId::new)
        .ifPresent(recruiterProject::setRecruiterId);
    Optional.ofNullable(record.get("projectCreatedAt", Timestamp.class))
        .map(DatabaseDslBaseRepository::convertTimestampToZonedDateTime).map(CreatedAt::new)
        .ifPresent(recruiterProject::setCreatedAt);
    Optional.ofNullable(record.get("projectUpdatedAt", Timestamp.class))
        .map(DatabaseDslBaseRepository::convertTimestampToZonedDateTime).map(UpdatedAt::new)
        .ifPresent(recruiterProject::setUpdatedAt);

    return recruiterProject;
  }

}
