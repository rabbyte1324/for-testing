# 📘 Implementation Guide

## Before Starting Training Step 1

- Read through the API development guideline: https://github.com/plan-b-co-jp/sd-development-guideline/tree/main/pages/backend/chapters
- Clone the repository **cm-training-backend-api-intern**: https://github.com/plan-b-co-jp/cm-training-backend-api-intern
- Setup MySQL in your local development environment and run database migration
  - Read and follow [README](../../../migration/README.md) guide in migrations folder
- Checkout from **main** and create your own training branch (e.g., `{your_name}_training_backend/main`).
- From the Ticket Template, duplicate and create your own ticket. When copying a PBI ticket, the related DBI child tickets will also be copied automatically. 
- After that, rename the template to your own name. Do the same for the DBI child tickets. 
- Example: **[PBI]【Template】Backend Training → [PBI]【Yourname】Backend Training**
- PBI Template Ticket: https://happy.plan-b.love/issues/33554

## Before Starting Coding for a Ticket

- Checkout from your training branch and create a new branch with the format **「DBI/xxxxx」**, where *xxxxx* is the ticket number. Example: **DBI/33555**

## After Completing Coding for a Ticket

- Create a Pull Request into your own training branch.
- Set the PR label to **DBI**.
- Fill in the PR description according to the template. The Test Result section must include:
  - Screenshot of API calls in Postman (Status code: 200, 400, 404)
  - Screenshot of successful unit tests on local environment
- Example: https://github.com/plan-b-co-jp/cm-training-backend-api-intern/pull/57
- Request a review from Copilot and fix comments if any.

## Sample APIs

- For catching up purpose, 3 APIs that were implemented using v4 template has been created in advance.
  - Create(POST) a new Project from Recruiter side:
    - Controller Class Name: RecruiterProjectController
    - Function Class Name: createRecruiterProject
  - Search(GET) for list of Projects from Recruiter side:
    - Controller Class Name: RecruiterProjectController
    - Function Class Name: searchRecruiterProjects
  - Update(PUT) Project Detail from Recruiter side:
    - Controller Class Name: RecruiterProjectController
    - Function Class Name: updateRecruiterProject

- [Sample API Controller Path](../../../apps/recruiter-project-api/src/main/java/com/training/intern/minijobmatch/recruiter/project/api/adapter/v4/controller/project/RecruiterProjectController.java)
