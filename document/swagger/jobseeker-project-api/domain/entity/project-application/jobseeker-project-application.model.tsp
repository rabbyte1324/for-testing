import "@swagger/packages";

import "../../../domain";
import "../../../shared";

namespace Entity;

using Enums;

@doc("JobseekerProjectApplication")
model JobseekerProjectApplication extends BaseEntity {
  @doc("Project Application ID")
  projectApplicationId: BaseType.ProjectApplicationId;

  @doc("Project ID")
  projectId: BaseType.ProjectId;

  @doc("Jobseeker ID")
  jobseekerId: BaseType.JobseekerId;

  @doc("Message")
  message: messageText;

  @doc("Status")
  status: ProjectApplicationStatus;
}
