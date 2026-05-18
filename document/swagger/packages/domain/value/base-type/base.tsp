namespace BaseType;

/**
 * Base Types
 */
@format("uuid")
@doc("UUID v4")
@example("550e8400-e29b-41d4-a716-446655440000")
scalar BaseId extends string;

@format("date-time")
@doc("ISO 8601 format datetime in JST (UTC+09:00)")
@example("2023-10-01T12:00:00+09:00")
scalar BaseDateTime extends string;

@doc("Created at")
scalar CreatedAt extends BaseDateTime;

@doc("Updated at")
scalar UpdatedAt extends BaseDateTime;