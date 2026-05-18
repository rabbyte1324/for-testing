import "@swagger/packages";

import "../../../shared";

namespace Entity;

using Enums;

@doc("RecruiterProject")
model RecruiterProject extends BaseEntity {
  @doc("Project ID")
  projectId: BaseType.ProjectId;

  @doc("Recruiter ID")
  recruiterId: BaseType.RecruiterId;

  @doc("Title")
  title: titleText;

  @doc("Description")
  description: descriptionText;

  @doc("Requirement")
  requirement: requirementText;

  @doc("Status")
  status: ProjectStatus;
}
