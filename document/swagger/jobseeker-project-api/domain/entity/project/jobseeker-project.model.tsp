import "@swagger/packages";

import "../../../domain";
import "../../../shared";

namespace Entity;

using Enums;

@doc("JobseekerProject")
model JobseekerProject extends BaseEntity {
  @doc("Project ID")
  projectId: BaseType.ProjectId;

  @doc("Jobseeker ID")
  jobseekerId: BaseType.JobseekerId;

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
