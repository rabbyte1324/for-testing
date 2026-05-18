# 4. Development Requirements - DDL (Data Definition Language)

---

## Explanation
- In this step, you will be required to define the DDL needed for your database.
- Below is the a sample DDL definition template

## Database Tables

### 4.1. Project Nomination Table

This table saves information when a company invites an jobseeker to work on a project.

```sql
USE mini_jobmatch;

-- Project Nomination table
-- This table keeps track of invitations sent from companies to jobseekers
CREATE TABLE project_nomination
(
    -- Write your table columns here
    -- (columns are like the fields in a form - they store specific pieces of information)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;
```
