import "@typespec/http";

namespace ErrorModel;

@doc("Basic interface for error information")
model IErrorInfo {
  code: string;
  userMessage: string;
  devMessage?: string;
  devInfo?: string;
}

@doc("BadRequestError")
model BadRequestErrorInfo extends IErrorInfo {
  code: "400";
  userMessage: "Invalid value was sent";
  devMessage?: "100:BadRequestException";
  devInfo?: "https://example.com/";
}

@doc("AuthenticationError")
model AuthenticationErrorInfo extends IErrorInfo {
  code: "401";
  userMessage: "Unauthorized access";
  devMessage?: "100:AuthenticationException";
  devInfo?: "https://example.com/";
}

@doc("ForbiddenError")
model ForbiddenErrorInfo extends IErrorInfo {
  code: "403";
  userMessage: "Access is forbidden";
  devMessage?: "100:ForbiddenException";
  devInfo?: "https://example.com/";
}

@doc("NotFoundError")
model NotFoundErrorInfo extends IErrorInfo {
  code: "404";
  userMessage: "Resource not found" | "The specified data does not exist";
  devMessage?: "100:NotFoundException";
  devInfo?: "https://example.com/";
}

@doc("InternalServerError")
model ServerErrorInfo extends IErrorInfo {
  code: "500" | "501" | "503";
  userMessage: "A problem has occurred";
  devMessage?: "100:Exception";
  devInfo?: "https://example.com/";
}

@doc("ErrorResponse")
model ErrorResponse<T> {
  error: T;
}

alias BadRequestError = BadRequestErrorInfo;
alias AuthenticationError = AuthenticationErrorInfo;
alias ForbiddenError = ForbiddenErrorInfo;
alias NotFoundError = NotFoundErrorInfo;
alias ServerError = ServerErrorInfo;
