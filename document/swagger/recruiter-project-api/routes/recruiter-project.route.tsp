import "@swagger/packages";

import "../domain/main.tsp";
import "../models/main.tsp";

import "@typespec/http";
import "@typespec/rest";
import "@typespec/openapi";

using TypeSpec.Http;
using ResponseModel;
using QueryModel;

@service(#{ title: "Mini JobMatch! / Recruiter Project API" })
@server("http://localhost:21002", "Mock Server")
@route("/v4/recruiter/project")
namespace RecruiterProjectsService;

// ----------------------------------------------------------
// Request body
// ----------------------------------------------------------
model CreateRecruiterProjectRequest {
  @doc("Title")
  title: titleText;

  @doc("Description")
  description: descriptionText;

  @doc("Requirement")
  requirement: requirementText;
}

model UpdateRecruiterProjectRequest {
  @doc("Project ID")
  projectId: BaseType.ProjectId;

  @doc("Title")
  title: titleText;

  @doc("Description")
  description: descriptionText;

  @doc("Requirement")
  requirement: requirementText;
}

model UpdateRecruiterProjectStatusRequest {
  @doc("Project ID")
  projectId: BaseType.ProjectId;
}

// ----------------------------------------------------------
// Query
// ----------------------------------------------------------
alias FindRecruiterProjectQuery = RequestQueries<{
  ...ProjectId;
}>;

// ----------------------------------------------------------
// Route
// ----------------------------------------------------------
@tag("RecruiterProject")
@route("RecruiterProject")
namespace RecruiterProject {
  @post
  @summary("CREATE | Create project")
  op create(
    ...HeaderModel.RecruiterRequestHeaders,
    @body projectRequest: CreateRecruiterProjectRequest,
  ): OkSuccessResponse<Entity.RecruiterProject> | CreateErrorResponse;

  @get
  @summary("FIND | Get project details")
  op find(
    ...HeaderModel.RecruiterRequestHeaders,
    ...FindRecruiterProjectQuery,
  ): OkSuccessResponse<Entity.RecruiterProject> | FindErrorResponse;

  @put
  @summary("UPDATE | Update project details")
  op update(
    ...HeaderModel.RecruiterRequestHeaders,
    @body updateRequest: UpdateRecruiterProjectRequest,
  ): OkSuccessResponse<Entity.RecruiterProject> | UpdateErrorResponse;

  @put
  @route("start")
  @summary("UPDATE | Start project")
  op updateProjectStatusToStart(
    ...HeaderModel.RecruiterRequestHeaders,
    @body statusRequest: UpdateRecruiterProjectStatusRequest,
  ): OkSuccessResponse<Entity.RecruiterProject> | UpdateErrorResponse;

  @put
  @route("cancel")
  @summary("UPDATE | Cancel project")
  op updateProjectStatusToCancel(
    ...HeaderModel.RecruiterRequestHeaders,
    @body statusRequest: UpdateRecruiterProjectStatusRequest,
  ): OkSuccessResponse<Entity.RecruiterProject> | UpdateErrorResponse;
}
