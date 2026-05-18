import "@swagger/packages";
import "@typespec/http";
import "../domain";
import "../models";

using TypeSpec.Http;
using ResponseModel;

@service(#{ title: "Mini JobMatch! / Jobseeker Project API" })
@server("http://localhost:21003", "Mock Server")
@route("/v4/jobseeker/project")
namespace JobseekerProjectsService;

// ----------------------------------------------------------
// Request body
// ----------------------------------------------------------
model CreateJobseekerProjectApplicationRequest {
  @doc("Project ID")
  projectId: BaseType.ProjectId;

  @doc("Message")
  message: messageText;
}

// ----------------------------------------------------------
// Route
// ----------------------------------------------------------
@tag("JobseekerProjectApplication")
@route("JobseekerProjectApplication")
namespace JobseekerProjectApplication {
  @post
  @summary("CREATE | Create Jobseeker Project Application")
  op create(
    ...HeaderModel.JobseekerRequestHeaders,
    ...CreateJobseekerProjectApplicationRequest,
  ): OkSuccessResponse<Entity.JobseekerProjectApplication> | CreateErrorResponse;
}
