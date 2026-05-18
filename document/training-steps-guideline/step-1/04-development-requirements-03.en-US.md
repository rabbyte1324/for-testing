# 📘 Development Requirements: Chapter 3 - API Specification

## GET /v4/user/Recruiter?recruiterId=xxxx

**Description:** Find recruiter API

**Request Headers:**

```
x-tracking-id: uuid
x-user-id: uuid
x-user-type: 1 | 2
```

**Response 200:**

```json
{
  "recruiterId": "uuid",
  "email": "contact@company.com",
  "phone": "+81-03-1234-5678",
  "representationName": "山田 太郎",
  "companyName": "株式会社Example",
  "createdAt": "2024-01-25T10:00:00+09:00",
  "updatedAt": "2024-01-25T10:00:00+09:00"
}
```

## GET /v4/user/Jobseeker?jobseekerId=xxxx

**Description:** Find jobseeker API

**Request Headers:**

```
x-tracking-id: uuid
x-user-id: uuid
x-user-type: 1 | 2
```

**Response 200:**

```json
{
  "jobseekerId": "uuid",
  "email": "jobseeker@example.com",
  "phone": "+81-03-1234-5678",
  "name": "佐藤 花子",
  "gender" : 0,
  "birthday": "2001/02/02",
  "city": "Hanoi",
  "street": "Cau Giay",
  "snsLink": "https://instagram.com/example_user",
  "followerCount": 50000,
  "createdAt": "2024-01-25T10:00:00+09:00",
  "updatedAt": "2024-01-25T10:00:00+09:00"
}
```

## Error response pattern

### Response 400 (Validation Error)

```json
{
  "logMessage": "[tracking-id]. Invalid request parameters.",
  "userMessage": "入力内容に誤りがあります。",
  "devMessage": "Validation failed for multiple fields",
  "devInfo": "See errors array for details",
  "errors": [
    {
      "field": "title",
      "message": "タイトルは必須です"
    }
  ]
}
```

### Response 401

```json
{
  "logMessage": "[tracking-id]. Authentication failed.",
  "userMessage": "認証に失敗しました。",
  "devMessage": "Invalid or expired token",
  "devInfo": "Token expired at 2024-01-25T09:00:00Z"
}
```

### Response 403

```json
{
  "logMessage": "[tracking-id]. Authorization failed: RecruiterId mismatch.",
  "userMessage": "権限がありません。",
  "devMessage": "RecruiterId in token does not match path parameter",
  "devInfo": "Token recruiterId: xxx, Path recruiterId: yyy"
}
```

### Response 500

```json
{
  "logMessage": "[tracking-id]. Internal Error.",
  "userMessage": "権限がありません。",
  "devMessage": "InternalException throws ",
  "devInfo": "Line 56 in file..."
}
```

## POST /v4/recruiter/project/RecruiterProject

**Description:** Create a new project by recruiter

**Request Headers:**

```
x-tracking-id: uuid
x-user-id: uuid
x-user-type: 1
```

**Request Body:**

```json
{
  "title": "string",
  "description": "string",
  "requirement": "string"
}
```

**Response 201:**

```json
{
  "projectId": "uuid",
  "recruiterId": "uuid",
  "title": "string",
  "description": "string",
  "requirement": "string",
  "status": 0,
  "createdAt": "2024-01-25T10:00:00+09:00",
  "updatedAt": "2024-01-25T10:00:00+09:00"
}
```

## GET /v4/recruiter/project/RecruiterProjects

**Description:** Search projects created by recruiter

**Request Headers:**

```
x-tracking-id: uuid
x-user-id: uuid
x-user-type: 1
```

**Query Parameters:**

```
?status=0,1,2
```

**Response 200:**

```json
{
  "total": 25,
  "items": [
    {
      "projectId": "uuid",
      "recruiterId": "uuid",
      "title": "string",
      "description": "string",
      "requirement": "string",
      "status": 0,
      "createdAt": "2024-01-25T10:00:00+09:00",
      "updatedAt": "2024-01-25T10:00:00+09:00"
    }
  ]
}
```

## GET /v4/recruiter/project/RecruiterProject?projectId=yyy

**Description:** Find project

**Request Headers:**

```
x-tracking-id: uuid
x-user-id: uuid
x-user-type: 1
```

**Response 200:**

```json
{
  "projectId": "uuid",
  "recruiterId": "uuid",
  "title": "string",
  "description": "string",
  "requirement": "string",
  "status": 0,
  "createdAt": "2024-01-25T10:00:00+09:00",
  "updatedAt": "2024-01-25T10:00:00+09:00"
}
```

## PUT /v4/recruiter/project/RecruiterProject

**Description:** Update project details

**Request Headers:**

```
x-tracking-id: uuid
x-user-id: uuid
x-user-type: 1
```

**Request Body:**

```json
{
  "projectId": "uuid",
  "title": "string",
  "description": "string",
  "requirement": "string"
}
```

**Response 200:**

```json
{
  "projectId": "uuid",
  "recruiterId": "uuid",
  "title": "string",
  "description": "string",
  "requirement": "string",
  "status": 0,
  "createdAt": "2024-01-25T10:00:00+09:00",
  "updatedAt": "2024-01-25T10:00:00+09:00"
}
```

## PUT /v4/recruiter/project/RecruiterProject/start

**Description:** Update project status to in_progress

**Request Headers:**

```
x-tracking-id: uuid
x-user-id: uuid
x-user-type: 1
```

**Request Body:**

```json
{
  "projectId": "uuid"
}
```

**Response 200:**

```json
{
  "projectId": "uuid",
  "recruiterId": "uuid",
  "title": "string",
  "description": "string",
  "requirement": "string",
  "status": 1,
  "createdAt": "2024-01-25T10:00:00+09:00",
  "updatedAt": "2024-01-25T10:00:00+09:00"
}
```

## PUT /v4/recruiter/project/RecruiterProject/cancel

**Description:** Update project status to canceled

**Request Headers:**

```
x-tracking-id: uuid
x-user-id: uuid
x-user-type: 1
```

**Request Body:**

```json
{
  "projectId": "uuid"
}
```

**Response 200:**

```json
{
  "projectId": "uuid",
  "recruiterId": "uuid",
  "title": "string",
  "description": "string",
  "requirement": "string",
  "status": 2,
  "createdAt": "2024-01-25T10:00:00+09:00",
  "updatedAt": "2024-01-25T10:00:00+09:00"
}
```

## GET /v4/recruiter/project/ProjectApplications

**Description:** Search project applications

**Request Headers:**

```
x-tracking-id: uuid
x-user-id: uuid
x-user-type: 1
```

**Query Parameters:**

```
?projectIds=xxx&status=1,2,3
```

**Response 200:**

```json
{
  "total": 15,
  "items": [
    {
      "projectApplicationId": "uuid",
      "projectId": "uuid",
      "jobseekerId": "uuid",
      "message": "string",
      "status": 0,
      "createdAt": "2024-01-25T10:00:00+09:00",
      "updatedAt": "2024-01-25T10:00:00+09:00"
    }
  ]
}
```

## PUT /v4/recruiter/project/ProjectApplication/accept

**Description:** Update application status to accepted

**Request Headers:**

```
x-tracking-id: uuid
x-user-id: uuid
x-user-type: 1
```

**Request Body:**

```json
{
  "projectId": "uuid",
  "projectApplicationId": "uuid"
}
```

**Response 200:**

```json
{
  "projectApplicationId": "uuid",
  "projectId": "uuid",
  "jobseekerId": "uuid",
  "message": "string",
  "status": 1,
  "createdAt": "2024-01-25T10:00:00+09:00",
  "updatedAt": "2024-01-25T12:00:00+09:00"
}
```

## PUT /v4/recruiter/project/ProjectApplication/reject

**Description:** Update application status to rejected

**Request Headers:**

```
x-tracking-id: uuid
x-user-id: uuid
x-user-type: 1
```

**Request Body:**

```json
{
  "projectId": "uuid",
  "projectApplicationId": "uuid"
}
```

**Response 200:**

```json
{
  "projectApplicationId": "uuid",
  "projectId": "uuid",
  "jobseekerId": "uuid",
  "message": "string",
  "status": 2,
  "createdAt": "2024-01-25T10:00:00+09:00",
  "updatedAt": "2024-01-25T12:00:00+09:00"
}
```

## GET /v4/jobseeker/project/JobseekerProjects

**Description:** Search projects for jobseekers

**Request Headers:**

```
x-tracking-id: uuid
x-user-id: uuid
x-user-type: 2
```

**Query Parameters:**

```
?projectIds=
```

**Response 200:**

```json
{
  "total": 50,
  "items": [
    {
      "projectId": "uuid",
      "jobseekerId": "uuid",
      "recruiterId": "uuid",
      "title": "string",
      "description": "string",
      "requirement": "string",
      "status": 0,
      "createdAt": "2024-01-25T10:00:00+09:00",
      "updatedAt": "2024-01-25T12:00:00+09:00"
    }
  ]
}
```

## GET /v4/jobseeker/project/JobseekerProject?projectId=yyy

**Description:** Find project for jobseeker

**Request Headers:**

```
x-tracking-id: uuid
x-user-id: uuid
x-user-type: 2
```

**Response 200:**

```json
{
  "projectId": "uuid",
  "recruiterId": "id",
  "jobseekerId": "uuid",
  "title": "string",
  "description": "string",
  "requirement": "string",
  "status": 0,
  "createdAt": "2024-01-25T10:00:00+09:00",
  "updatedAt": "2024-01-25T12:00:00+09:00"
}
```

## GET /v4/jobseeker/project/JobseekerProjectApplications?projectIds=yyy,xxx

**Description:** Search applications by jobseeker

**Request Headers:**

```
x-tracking-id: uuid
x-user-id: uuid
x-user-type: 2
```

**Response 200:**

```json
{
  "total": 8,
  "items": [
    {
      "projectApplicationId": "uuid",
      "projectId": "uuid",
      "jobseekerId": "uuid",
      "message": "string",
      "status": 0,
      "createdAt": "2024-01-25T10:00:00+09:00",
      "updatedAt": "2024-01-25T12:00:00+09:00"
    }
  ]
}
```

## POST /v4/jobseeker/project/JobseekerProjectApplication

**Description:** Apply to a project

**Request Headers:**

```
x-tracking-id: uuid
x-user-id: uuid
x-user-type: 2
```

**Request Body:**

```json
{
  "message": "string",
  "projectId": "UUID"
}
```

**Response 201:**

```json
{
  "projectApplicationId": "uuid",
  "projectId": "uuid",
  "jobseekerId": "uuid",
  "message": "string",
  "status": 0,
  "createdAt": "2024-01-25T10:00:00+09:00",
  "updatedAt": "2024-01-25T12:00:00+09:00"
}
```

### Response 400

```json
{
  "logMessage": "[tracking-id]. Project is not open or already applied.",
  "userMessage": "このプロジェクトは募集終了または既に応募済みです。",
  "devMessage": "Project status: in_progress, existing application found",
  "devInfo": "Previous application ID: xxx, created at 2024-01-24T10:00:00+09:00"
}
```