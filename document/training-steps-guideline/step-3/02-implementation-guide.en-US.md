# Implementation Guide

---

## 1. Before You Start

- Make sure you have completed Step 2 before starting Step 3.
- Make sure you understand the training purpose in Step 3.
- From the Ticket Template, duplicate and create your own ticket. When copying a PBI ticket, the related DBI child
  tickets will also be copied automatically.
- After that, rename the template to your own name. Do the same for the DBI child tickets.
- Example: **[PBI]【Template】Backend Training → [PBI]【Yourname】Backend Training**
- PBI Template Ticket: https://happy.plan-b.love/issues/33931
- Checkout from your training branch and create a new branch with the format 「DBI/xxxxx」, where xxxxx is the ticket
  number. Example: DBI/33555

## 2. Implementation Steps

- Firstly, focusing on creating the Domain Design based on the given business requirements. Since Domain Design is a
  very crucial step in JobMatch! System Design, everything starts from here.
- Then, design the API Endpoints, API Specification and DDL Definition
- Design the feature list, domain design, and API design on Figma.
- Create the OpenAPI specification based on the API design you created on Figma in the `document/swagger` folder of the
  `cm-training-backend-api-intern` repository.
- Design the DDL (database table definitions) that match the business requirements in the
  `migration/mini-jobmatch/scripts` folder of the
  `cm-training-backend-api-intern` repository.
- Run the migration to create the tables in your local database.
- After creating the tables, run the command to generate the corresponding JOOQ
  classes. [Guide](../../../README.md#2-build-java-application)

## 3. After Implementation

- For the feature list, domain design, and API design on Figma, create a thread and attach the Figma link in your thread
  so
  reviewers can review it.
- Create a Pull Request for the OpenAPI & DDL into your own training branch.
- Set the PR label to **DBI**.
- Fill in the PR description according to the template. The Test Result section must include:
  - Screenshot of successful run on local environment
- Example: https://github.com/plan-b-co-jp/cm-training-backend-api-intern/pull/57
- Request a review from Copilot and fix comments if any.

---

## 4. Important Notes:

- All rules about coding standards, commit messages, PR descriptions, etc., apply the same as in previous training
  steps.
- In this step, you only need to design the Domain, API, and DDL. You don't need to implement the API logic yet.
