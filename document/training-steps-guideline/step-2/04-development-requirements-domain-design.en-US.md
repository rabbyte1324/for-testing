# 4. Development Requirements - Domain Design

*Note: The data structures below are shown using simple TypeScript examples to make them easy to understand. When you write your actual code, you'll need to create these as Java classes, enums, and objects instead.*

*Also, note that the domain design shown below is not the exact final version. You will need to adjust it to fit the DDD (Domain-Driven Design) structure of the project.*

---

## 4.1 ProjectNominationBase (Basic Invitation Information)

This holds the core details of an invitation.

```typescript
type ProjectNominationBase = {
  content: string,
  incentive: number
}
```

## 4.2 ProjectNomination (Complete Invitation Record)

This is the full invitation record with all its details and tracking information.

```typescript
type ProjectNomination = {
  projectNominationId: 'UUID',
  projectId: 'UUID',
  projectNomination: ProjectNominationBase,
  status: 'invited' | 'accepted' | 'rejected',
  createdAt: datetime,
  updatedAt: datetime
}
```

## 4.3 RecruiterProject (Company's View of a Project)

This shows how a company sees their project with all the jobseekers they invited.

```typescript
type RecruiterProject = {
  recruiter: Recruiter,
  project: Project,
  projectNominations: ProjectNomination[]
}
```

## 4.4 JobseekerProject (Jobseeker's View of a Project)

This shows how an jobseeker sees a project they were invited to.

```typescript
type JobseekerProject = {
  jobseeker: Jobseeker,
  project: Project,
  projectNomination: ProjectNomination
}
```
