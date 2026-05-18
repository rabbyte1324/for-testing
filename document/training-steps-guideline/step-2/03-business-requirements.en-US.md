# 3. Business Requirements

---

## 3.1 Feature List
- This feature will include the following functions:
  - Recruiters can send project invitations to specific jobseekers.
  - Jobseekers can view the list of invitations they have received.
  - Jobseekers can accept or reject project invitations.

---

# 3.2 Business Logic

## 3.2.1 Recruiter - "Nominate Jobseeker"

### 3.2.1.1 Core Rules
- Recruiter can invite **one or multiple jobseekers** to their owned project
- Each nomination is linked to **exactly one jobseeker** and **one project**
- A project can have **multiple nominations**

### 3.2.1.2 On Creation
- `status = invited` (default)

### 3.2.1.3 Validation
- Recruiter **must own** the project
- Project status **must be** `open`
- Cannot nominate if jobseeker has already applied to project and:
  - Application is `pending`, OR
  - Application is `accepted`

## 3.2.2 Jobseeker - "Respond to Nomination"

### 3.2.2.1 Core Rules
- Jobseeker can **accept or reject** a nomination only if `status = invited`
- Can only respond when project's `status = open`

### 3.2.2.2 On Accept
- `status → accepted`

### 3.2.2.3 On Reject
- `status → rejected`

---

## 3.3 Validation Summary

### 3.3.1 Recruiter
- Must own the project
- Project must be `open`
- Cannot nominate if jobseeker already has pending/accepted application

### 3.3.2 Jobseeker
- Can only accept/reject their own nomination
- Only when nomination `status = invited`
- Only when project `status = open`

---

# 3.4 User Flow

## Explanation
- Below are user flow diagrams for the different roles in the system, illustrating how they interact with the newly added features.
- These flows will help you better understand how to design APIs and the necessary endpoints to support the new features.
- Blue flows represent existing features from Step 1, while orange flows represent new features that need to be added in Step 2.

## 3.4.1 User Flow

![img](images/03-user-flow.png)

## 3.4.2 Recruiter Flow

![img](images/03-recruiter-flow.png)

## 3.4.3 Jobseeker Flow

![img](images/03-jobseeker-flow.png)
