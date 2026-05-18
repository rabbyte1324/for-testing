import "@swagger/packages";

namespace Entity;

@doc("BaseEntity")
model BaseEntity {
  @doc("Created at")
  createdAt: BaseType.CreatedAt;

  @doc("Updated at")
  updatedAt: BaseType.UpdatedAt;
}
