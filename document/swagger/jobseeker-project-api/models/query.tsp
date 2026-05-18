import "@swagger/packages";
import "@typespec/http";

namespace QueryModel;

using TypeSpec.Http;

@doc("Search query parameters")
model RequestQueries<T = {}> {
  ...T;
}

@doc("Project IDs query")
model ProjectIds {
  @query("projectIds")
  @doc("Project IDs")
  projectIds?: BaseType.ProjectId[];
}
