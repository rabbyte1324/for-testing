import "@swagger/packages";
import "@typespec/http";

import "../shared";

namespace QueryModel;

using TypeSpec.Http;
using Enums;

@doc("Search query parameters")
model RequestQueries<T = {}> {
  ...T;
}

@doc("Project status query")
model ProjectStatuses {
  @query("status")
  @doc("Project status")
  status?: ProjectStatus[];
}

@doc("Project application status query")
model ProjectApplicationStatuses {
  @query("status")
  @doc("Project application status")
  status?: ProjectApplicationStatus[];
}

@doc("Project ID query")
model ProjectId {
  @query("projectId")
  @doc("projectId")
  projectId: BaseType.ProjectId;
}

@doc("Project IDs query")
model ProjectIds {
  @query("projectIds")
  @doc("Project IDs")
  projectIds?: BaseType.ProjectId[];
}
