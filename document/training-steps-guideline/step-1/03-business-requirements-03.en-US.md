# 📘 Business Requirements: Chapter 3 — Detail Business Logic

This chapter summarizes what each role (Recruiter and Jobseeker) can do.

## 1. What the Recruiter can do

### 1.1 Create a project

* Provide title, description, requirement.
* New projects start in open status.

### 1.2 View & edit project

* See project details at any time.
* Edit title/description/requirement while the project is open.
* See the list of all applications and each application’s status.

### 1.3 Manage applications

* For each pending application, choose accept or reject.
* Decisions are final; once accepted/rejected, it cannot be changed back to another status.

### 1.4 Start the project

Allowed only when:

* There are no pending applications, and
* There is at least one accepted application.

Starting the project switches status to in_progress.

### 1.5 Cancel the project

Allowed only when no application is accepted (i.e., zero accepted).
Cancelling switches status to cancelled and stops further applications.
Decisions are final, once cancelled it cannot be changed back to open.

### 1.6 Guardrails & business rules

* You cannot start a project while any application is still pending.
* You cannot start a project with zero accepted applications.
* You cannot cancel a project that already has accepted applications.
* While in_progress or canceled, project details are view-only (no more edits to scope fields).

### 1.7 Visibility

* The recruiter can see all applications to their projects (pending/accepted/rejected).

## 2. What the Jobseeker can do

### 2.1 Discover projects

* Browse or search open projects only.
* Can search in_progress project if jobseeker has applied to those projects and got accepted.

### 2.2 View project details

* See title, description, requirement, and status.
* If status is open, the project is available to apply.
* Can only see in_progress or open status project.

### 2.3 Apply to project

* Submit an application message while the project is open.
* New applications start as pending.
* If already applied, cannot apply again to the same project.

### 2.4 Track my applications

* View all applications they created.

### 2.5 Guardrails & business rules

* Can only apply when project status is open.
* One application per jobseeker per project.
* After the recruiter decides, the jobseeker sees the final status (accepted or rejected).
* Once the project moves to in_progress or canceled, the jobseeker cannot submit a new application.
