# 2. Implementation Flow

---

## Before You Start
- Make sure you have completed Step 1 before starting Step 2.
- Make sure you understand the business requirements in Step 2. If anything is unclear, refer back to the Step 1 documentation or ask your instructor.
- Merge the `origin/step-2-incorrect-domain` branch into your working branch to ensure you have the latest domain design. Handle all merge conflicts if any occur.
- Checkout from your training branch and create a new branch with the format 「DBI/xxxxx」, where xxxxx is the ticket number. Example: DBI/33555
- From the Ticket Template, duplicate and create your own ticket. When copying a PBI ticket, the related DBI child tickets will also be copied automatically.
- After that, rename the template to your own name. Do the same for the DBI child tickets.
- Example: **[PBI]【Template】Backend Training → [PBI]【Yourname】Backend Training**
- PBI Template Ticket: https://happy.plan-b.love/issues/33925

## Implementation Steps
- Focus on restructuring the domain following DDD (Domain-Driven Design) principles based on the given domain design.
- Implementing the new features related to project nomination, specifically:
  - Invite jobseeker to join project (Recruiter API)
  - Accept/reject nomination (Jobseeker API)

- Using your existing knowledge, define the API endpoints, necessary API specifications, and Swagger documentation for the new features.
- Ensure that the API endpoints follow the API design principles learned in the "[Endpoint V4 Design](https://github.com/plan-b-co-jp/sd-development-guideline/blob/main/pages/backend/chapters/02-endpoint-v4-design.en-US.md)" chapter.
- After defining the API endpoints, design the necessary database tables to support the new functionalities.
- Finally, implementation for the new APIs based on the given requirements and the API definitions you created.
- And write unit tests to verify functionality.
- Starting from Step 2, you need to follow these rules: 
  - Don't create or modify more than 10 files in one PR to make reviewing easier.
  - For tickets that need multiple PRs, split them into smaller branches following this naming pattern: DBI/xxxxx_1, DBI/xxxxx_2,...
  - Don't use push-force on training branches

## After Implementation
- Create a Pull Request into your own training branch.
- Set the PR label to **DBI**.
- Fill in the PR description according to the template. The Test Result section must include:
  - Screenshot of API calls in Postman (Status code: 200, 400, 404)
  - Screenshot of successful unit tests on local environment
- Example: https://github.com/plan-b-co-jp/cm-training-backend-api-intern/pull/57
- Request a review from Copilot and fix comments if any.
