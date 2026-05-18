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
alias SearchRecruiterProjectsQuery = RequestQueries<{
  ...ProjectStatuses;
}>;

// ----------------------------------------------------------
// Route
// ----------------------------------------------------------
@tag("RecruiterProjects")
@route("RecruiterProjects")
namespace RecruiterProjects {
  @get
  @summary("SEARCH | Search projects")
  op search(
    ...HeaderModel.RecruiterRequestHeaders,
    ...SearchRecruiterProjectsQuery,
  ): OkSuccessResponse<Aggregation.RecruiterProjects> | SearchErrorResponse;
}
