namespace Enums;

@doc("Project status")
enum ProjectStatus {
    @doc("The project is open and not started yet")
    OPEN: 1,

    @doc("The project is currently in progress")
    IN_PROGRESS: 2,

    @doc("The project has been canceled")
    CANCELED: 3,
}
