import "@swagger/packages";

import "../domain/main.tsp";
import "../models/main.tsp";

import "@typespec/http";

using TypeSpec.Http;
using ResponseModel;
using QueryModel;

@service(#{ title: "Mini JobMatch! / Recruiter Project API" })
@server("http://localhost:21002", "Mock Server")
@route("/v4/recruiter/project")
namespace RecruiterProjectsService;

// ----------------------------------------------------------
// Query
// ----------------------------------------------------------
model UpdateProjectApplicationAcceptRequest {
  @doc("Project ID")
  projectId: BaseType.ProjectId;

  @doc("Project Application ID")
  projectApplicationId: BaseType.ProjectApplicationId;
}

model UpdateProjectApplicationRejectRequest {
  @doc("Project ID")
  projectId: BaseType.ProjectId;

  @doc("Project Application ID")
  projectApplicationId: BaseType.ProjectApplicationId;
}

// ----------------------------------------------------------
// Route
// ----------------------------------------------------------
@tag("RecruiterProjectApplication")
@route("RecruiterProjectApplication")
namespace RecruiterProjectApplication {
  @put
  @route("accept")
  @summary("UPDATE | Update project application status to ACCEPTED")
  op updateProjectApplicationStatusToAccept(
    ...HeaderModel.RecruiterRequestHeaders,
    @body statusRequest: UpdateProjectApplicationAcceptRequest,
  ): OkSuccessResponse<Entity.RecruiterProjectApplication> | UpdateErrorResponse;

  @put
  @route("reject")
  @summary("UPDATE | Update project application status to REJECTED")
  op updateProjectApplicationStatusToReject(
    ...HeaderModel.RecruiterRequestHeaders,
    @body statusRequest: UpdateProjectApplicationRejectRequest,
  ): OkSuccessResponse<Entity.RecruiterProjectApplication> | UpdateErrorResponse;
}
