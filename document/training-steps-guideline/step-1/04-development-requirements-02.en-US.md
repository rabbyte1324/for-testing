# 📘 Development Requirements: Chapter 2 - API Overview

Below is a single consolidated table summarizing:

* **What the API does (business meaning)**
* **HTTP method & endpoint**

## 🧩 Complete API Summary Table

| Category                   | API                  | Method & Endpoint                                          | What It Does (Simple Explanation)                                |
| -------------------------- | -------------------- | ---------------------------------------------------------- | ---------------------------------------------------------------- |
| **User API**               | Find Recruiter       | `GET /v4/user/Recruiter?recruiterId=`                      | Get recruiter profile (company info).                            |
|                            | Find Jobseeker      | `GET /v4/user/Jobseeker?jobseekerId=`                    | Get jobseeker profile (name, SNS, followers).                   |
| **Recruiter Project API**  | Create Project       | `POST /v4/recruiter/project/RecruiterProject`              | Create a new project (starts in **open** status).                |
|                            | Search Projects      | `GET /v4/recruiter/project/RecruiterProjects`              | List all projects owned by recruiter.                            |
|                            | Find Project         | `GET /v4/recruiter/project/RecruiterProject?projectId=`    | Get full details of one project.                                 |
|                            | Update Project       | `PUT /v4/recruiter/project/RecruiterProject`               | Edit project title/description/requirement (only when **open**). |
|                            | Start Project        | `PUT /v4/recruiter/project/RecruiterProject/start`         | Move project to **in_progress** (requires accepted apps).        |
|                            | Cancel Project       | `PUT /v4/recruiter/project/RecruiterProject/cancel`        | Cancel project (only when no accepted apps).                     |
|                            | View Applications    | `GET /v4/recruiter/project/ProjectApplications`            | List all jobseeker applications for project(s).                 |
|                            | Accept Application   | `PUT /v4/recruiter/project/ProjectApplication/accept`      | Mark an application as **accepted** (final decision).            |
|                            | Reject Application   | `PUT /v4/recruiter/project/ProjectApplication/reject`      | Mark an application as **rejected** (final decision).            |
| **Jobseeker Project API** | Search Projects      | `GET /v4/jobseeker/project/JobseekerProjects`            | Show projects jobseekers can view (mainly **open**).            |
|                            | Find Project         | `GET /v4/jobseeker/project/JobseekerProject?projectId=`  | View project details (title, requirement, status).               |
|                            | View My Applications | `GET /v4/jobseeker/project/JobseekerProjectApplications` | Show applications submitted by jobseeker.                       |
|                            | Apply to Project     | `POST /v4/jobseeker/project/JobseekerProjectApplication` | Submit an application with message (only once per project).      |
