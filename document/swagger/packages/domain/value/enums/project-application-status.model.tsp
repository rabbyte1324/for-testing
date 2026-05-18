namespace Enums;

@doc("Project application status")
enum ProjectApplicationStatus {
    @doc("The project application is pending review")
    PENDING: 1,

    @doc("The project application has been accepted")
    ACCEPTED: 2,

    @doc("The project application has been rejected")
    REJECTED: 3,
}
