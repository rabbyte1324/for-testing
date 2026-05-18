import "@swagger/packages";
import "@typespec/http";
import "../domain";
import "../models";

using TypeSpec.Http;
using ResponseModel;
using QueryModel;

@service(#{ title: "Mini JobMatch! / Jobseeker Project API" })
@server("http://localhost:21003", "Mock Server")
@route("/v4/jobseeker/project")
namespace JobseekerProjectsService;

// ----------------------------------------------------------
// Query
// ----------------------------------------------------------
alias FindJobseekerProjectQuery = RequestQueries<{
  @query("projectId")
  @doc("Project ID")
  projectId: BaseType.ProjectId;
}>;

// ----------------------------------------------------------
// Route
// ----------------------------------------------------------

@tag("JobseekerProject")
@route("JobseekerProject")
namespace JobseekerProject {
  @get
  @summary("FIND | Find Jobseeker Project")
  op find(
    ...HeaderModel.JobseekerRequestHeaders,
    ...FindJobseekerProjectQuery,
  ): OkSuccessResponse<Entity.JobseekerProject> | FindErrorResponse;
}
