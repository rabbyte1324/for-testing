# 📘 Development Requirements: Chapter 1 - Domain Classes

*Note: For easier reading and documentation purposes, the following data model is written in TypeScript-like type definitions. However, for actual backend development, please convert these types into Java classes, enums, and objects.*

## Entity Types

```ts
type RecruiterAccount {
  email: string,
  phone: string,
}

type JobseekerAccount {
  email: string,
  phone: string,
}

type Address {
  street: string,
  city: string
}

type JobseekerSocialMediaInstagramBase {
  snsLink: string, 
  followCount: number
} 

type RecruiterBase {
  companyName: string,
  representationName: string
}

type JobseekerBase {
  name: string,
  gender: 'male' | 'female' | 'other',
  birthday: date
}

type ProjectBase {
  title: string,
  description: string,
  requirement: string,
  status: 'open' | 'in_progress' | 'canceled',
}

type ProjectApplicationBase {
  message: string,
  status: 'pending' | 'accepted' | 'rejected'
}
```

## Collection Types

```ts
type Recruiter {
  recruiterId: 'UUID',
  recruiterAccount: RecruiterAccount,
  recruiterBase: RecruiterBase,
  createdAt: datetime,
  updatedAt: datetime,
}

type Jobseeker {
  jobseekerId: 'UUID',
  jobseekerAccount: JobseekerAccount, 
  jobseekerBase: JobseekerBase,
  address: Address,
  jobseekerSocialMediaInstagramBase : JobseekerSocialMediaInstagramBase 
  createdAt: datetime,
  updatedAt: datetime
}

type RecruiterProject {
  //search field
  projectId: 'UUID',
  recruiterId: 'UUID',
  jobseekerId: 'UUID',
  
  projectBase: ProjectBase,
  
  createdAt: datetime,
  updatedAt: datetime
}

type RecruiterProjectApplication {
   //search field
  projectApplicationId: 'UUID',
  recruiterId: 'UUID',
  jobseekerId: 'UUID',
  projectId: 'UUID',
  
  projectApplicationBase: ProjectApplicationBase
  
  createdAt: datetime,
  updatedAt: datetime
}     

type JobseekerProject {
  //search field
  projectId: 'UUID',
  recruiterId: 'UUID',
  jobseekerId: 'UUID',
  
  project: ProjectBase,
  
  createdAt: datetime,
  updatedAt: datetime
}

type JobseekerProjectApplication {
   //search field
  projectApplicationId: 'UUID',
  recruiterId: 'UUID',
  jobseekerId: 'UUID',
  projectId: 'UUID',
  
  projectApplicationBase: ProjectApplicationBase
  
  createdAt: datetime,
  updatedAt: datetime
}
```

## Aggregation Types

```ts
type RecruiterProjectApplications {
  projectProjectApplicationIds: UUID[],
  projectIds: UUID[],
  jobseekerIds: UUID[],
  projectApplications: RecruiterProjectApplication[]
}

type JobseekerProjectApplications {
  projectProjectApplicationIds: UUID[],
  projectIds: UUID[],
  projectApplications: JobseekerProjectApplication[]
}
```
