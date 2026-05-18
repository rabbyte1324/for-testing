import "../../../domain";

namespace Aggregation;

@doc("BaseAggregation")
model BaseAggregation<T> {
  @doc("Number of items")
  @example(1)
  total: int32;

  @doc("Items")
  items: T[];
}
