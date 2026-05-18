import "@typespec/http";

import "@swagger/packages";

namespace QueryModel;

using TypeSpec.Http;

@doc("Search query parameters")
model RequestQueries<T = {}> {
  ...T;
}

@doc("Recruiter ID query")
model RecruiterId {
  @query("recruiterId")
  @doc("Recruiter ID")
  recruiterId: BaseType.RecruiterId;
}

@doc("Jobseeker ID query")
model JobseekerId {
  @query("jobseekerId")
  @doc("Jobseeker ID")
  jobseekerId: BaseType.JobseekerId;
}
