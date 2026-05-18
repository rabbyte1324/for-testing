import "../models";
import "../domain";

import "@typespec/http";
import "@typespec/rest";
import "@typespec/openapi";

using TypeSpec.Http;
using ResponseModel;
using QueryModel;

@service(#{ title: "Mini JobMatch! / User API" })
@server("http://localhost:21001", "Mock Server")
@route("/v4/user")
namespace UserService;

// ----------------------------------------------------------
// Query
// ----------------------------------------------------------
alias FindJobseekerQuery = RequestQueries<{
  ...JobseekerId;
}>;

alias FindRecruiterQuery = RequestQueries<{
  ...RecruiterId;
}>;

// ----------------------------------------------------------
// Route
// ----------------------------------------------------------
@tag("Recruiter")
@route("Recruiter")
namespace Recruiter {
  @get
  @summary("FIND | Find recruiter information")
  op find(
    ...HeaderModel.RequestHeaders,
    ...FindRecruiterQuery,
  ): OkSuccessResponse<Entity.Recruiter> | FindErrorResponse;
}

@tag("Jobseeker")
@route("Jobseeker")
namespace Jobseeker {
  @get
  @summary("FIND | Find jobseeker information")
  op find(
    ...HeaderModel.RequestHeaders,
    ...FindJobseekerQuery,
  ): OkSuccessResponse<Entity.Jobseeker> | FindErrorResponse;
}
