import "@typespec/http";

import "../models/error.model.tsp";

namespace ResponseModel;

using TypeSpec.Http;

model SuccessResponse<T extends numeric, D> {
  @statusCode _: T;
  @body data: D;
}

model ErrorResponse<T extends numeric, D> {
  @statusCode _: T;
  @body error: D;
}

alias OkSuccessResponse<T> = SuccessResponse<200, T>;

alias BadRequestErrorResponse = ErrorResponse<400, ErrorModel.BadRequestError>;
alias AuthenticationErrorResponse = ErrorResponse<
  401,
  ErrorModel.AuthenticationError
>;
alias ForbiddenErrorResponse = ErrorResponse<403, ErrorModel.ForbiddenError>;
alias NotFoundErrorResponse = ErrorResponse<404, ErrorModel.NotFoundError>;
alias InternalServerErrorResponse = ErrorResponse<500, ErrorModel.ServerError>;

alias FindErrorResponse =
  | BadRequestErrorResponse
  | AuthenticationErrorResponse
  | ForbiddenErrorResponse
  | NotFoundErrorResponse
  | InternalServerErrorResponse;

alias SearchErrorResponse =
  | BadRequestErrorResponse
  | AuthenticationErrorResponse
  | ForbiddenErrorResponse
  | InternalServerErrorResponse;

alias CreateErrorResponse =
  | BadRequestErrorResponse
  | AuthenticationErrorResponse
  | ForbiddenErrorResponse
  | NotFoundErrorResponse
  | InternalServerErrorResponse;

alias UpdateErrorResponse =
  | BadRequestErrorResponse
  | AuthenticationErrorResponse
  | ForbiddenErrorResponse
  | NotFoundErrorResponse
  | InternalServerErrorResponse;

alias DeleteErrorResponse =
  | BadRequestErrorResponse
  | AuthenticationErrorResponse
  | ForbiddenErrorResponse
  | NotFoundErrorResponse
  | InternalServerErrorResponse;

alias PatchErrorResponse =
  | BadRequestErrorResponse
  | AuthenticationErrorResponse
  | ForbiddenErrorResponse
  | NotFoundErrorResponse
  | InternalServerErrorResponse;
