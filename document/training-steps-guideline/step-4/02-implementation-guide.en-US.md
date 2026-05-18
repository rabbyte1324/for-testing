# Implementation Guide

---

## Before You Start

- Make sure you have completed Step 3 before starting Step 4.
- Make sure you understand the training purpose in Step 3.
- From the Ticket Template, duplicate and create your own ticket. When copying a PBI ticket, the related DBI child
  tickets will also be copied automatically.
- After that, rename the template to your own name. Do the same for the DBI child tickets.
- Example: **[PBI]【Template】Backend Training → [PBI]【Yourname】Backend Training**
- PBI Template Ticket: https://happy.plan-b.love/issues/33935
- Checkout from your training branch and create a new branch with the format 「DBI/xxxxx」, where xxxxx is the ticket
  number. Example: DBI/33555

## Implementation Steps
- Focus on restructuring the domain following DDD (Domain-Driven Design) principles based on the given domain design.
- Design the domain design and API design on Figma.
- Create the OpenAPI specification based on the API design you created on Figma in the `document/swagger` folder of the
  `cm-training-backend-api-intern` repository.
- Design the DDL to create tables that match the business requirements in the `migration/mini-jobmatch/scripts` folder of the
  `cm-training-backend-api-intern` repository.
- Run the migration to create the tables in your local database.
- After creating the tables, run the command to generate the corresponding JOOQ classes. [Guide](../../../README.md#2-build-java-application)

## After Implementation

- For the domain design and API design on Figma, create a thread and attach the Figma link in your thread so that
  reviewers can review it.
- Create a Pull Request for the OpenAPI & DDL into your own training branch.
- Set the PR label to **DBI**.
- Fill in the PR description according to the template. The Test Result section must include:
  - Screenshot of successful run on local environment
- Example: https://github.com/plan-b-co-jp/cm-training-backend-api-intern/pull/186
- Request a review from Copilot and fix comments if any.
- Note: All rules about coding standards, commit messages, PR descriptions, etc., apply the same as in previous training
  steps.
