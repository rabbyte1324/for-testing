import "@swagger/packages";
import "@typespec/http";

import "../shared";

namespace HeaderModel;

using TypeSpec.Http;
using Enums;

@doc("Common request header model")
model CommonHeaders {
  @header("x-tracking-id")
  @doc("X-Tracking-Id")
  @example("f47ac10b-58cc-4372-a567-0e02b2c3d479")
  xTrackingId: uuidv4;

  @header("x-user-type")
  @doc("X-User-Type 1:Recruiter, 2:Jobseeker")
  @example(UserType.RECRUITER)
  xUserType: UserType;
}

@doc("Base request header model")
model RequestHeaders<T = {}> {
  ...CommonHeaders;
  ...T;
}

alias RecruiterRequestHeaders = RequestHeaders<{
  @header("x-user-id")
  @doc("X-User-Id")
  @example("affd9086-15ac-474d-95bd-1f626655b1e8")
  xUserId: uuidv4;
}>;
