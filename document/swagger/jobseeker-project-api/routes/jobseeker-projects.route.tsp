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
alias SearchJobseekerProjectsQuery = RequestQueries<{
  @query("projectIds")
  @doc("Project IDs")
  projectIds?: BaseType.ProjectId[];
}>;

// ----------------------------------------------------------
// Route
// ----------------------------------------------------------
@tag("JobseekerProjects")
@route("JobseekerProjects")
namespace JobseekerProjects {
  @get
  @summary("SEARCH | Search Jobseeker Projects")
  op search(
    ...HeaderModel.JobseekerRequestHeaders,
    ...SearchJobseekerProjectsQuery,
  ): OkSuccessResponse<Aggregation.JobseekerProjects> | SearchErrorResponse;
}
