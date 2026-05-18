# Business Requirements: Chapter 3 — Detailed Business Logic

---

# 1. Business Logic

**"Work" Structure**

Each Jobseeker has **exactly 1 Work** for each project they participate in.

**When a project becomes active & the jobseeker list is finalized, the system automatically:**

* Creates *1 Work* for each participating jobseeker.
* Initial field values:

  * `status = in_progress` (work is ongoing)
  * `revisionCount = 0` (number of times work was revised)
  * `maxRevisionLimit = 5` (maximum allowed revisions, default)
  * `evidence = null` (proof of work, empty at start)
  * `metrics = null` (performance numbers, empty at start)
  * `rating = null` (review score, empty at start)
* Ensures: no duplicate Work is created for the same project + jobseeker.

## 2. Jobseeker - "My Works"

### 2.1. View List

Jobseeker can view all their Works:

* Currently active Works
* Works from past projects

### 2.2. View Details

Jobseeker can open and view a specific Work:

* Current status
* Number of revisions used
* Maximum revision limit
* Most recent submission
* Reviews (if available)

### 2.3. Submit Work / Resubmit

Jobseeker can submit Work when these conditions are met:

* `status = {in_progress, rejected}`
* `revisionCount < maxRevisionLimit`

**When submitting, jobseeker must provide:**

* `evidenceUrl` (required - link to their work)
* Basic metrics: likes, comments, shares, engagement rate

**Result after submission:**

* `status → submitted` (changes to "submitted")
* `revisionCount` **does not increase** when submitting
* Cannot submit if:

  * `status = approved` (already approved)
  * Revision limit reached (locked)

## 3. Recruiter (Company) – "Review & Rate Work"

### 3.1. Search / View List

Recruiter can:

* Filter Works by project
* View Work details

### 3.2. Approve Work

If Work is in `submitted` status:

* Recruiter can **approve** it
* System updates:

  * `status = approved`

### 3.3. Reject Work

If Work is in `submitted` status:

* Recruiter can **reject** it
* Result after rejection:

  * `revisionCount += 1` (revision count increases by 1)
  * If `revisionCount < maxRevisionLimit` & `status = rejected` → allows jobseeker to resubmit

* Additionally, if `revisionCount == maxRevisionLimit` → auto-approved; further submissions blocked

### 3.4. Rate Work

After Work is approved:

* Recruiter can give a score from 0 → 10
* Rating **does not change the status**
* Can only rate **once**
