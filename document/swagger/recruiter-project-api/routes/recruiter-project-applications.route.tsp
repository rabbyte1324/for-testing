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
alias SearchRecruiterApplicationsRequest = RequestQueries<{
  ...ProjectIds;
  ...ProjectApplicationStatuses;
}>;

// ----------------------------------------------------------
// Route
// ----------------------------------------------------------
@tag("RecruiterProjectApplications")
@route("RecruiterProjectApplications")
namespace RecruiterProjectApplications {
  @get
  @summary("SEARCH | Search project applications")
  op search(
    ...HeaderModel.RecruiterRequestHeaders,
    ...SearchRecruiterApplicationsRequest,
  ): OkSuccessResponse<Aggregation.RecruiterProjectApplications> | SearchErrorResponse;
}
