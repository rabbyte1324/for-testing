# 📘 Business Requirements: Chapter 2 — Feature Lists and User Flow

## 1. Feature List

### 1.1 Account Management

- Get recruiter profile
- Get jobseeker profile

### 1.2 Recruiter Features

#### 1.2.1 Project Management

- Create project
- Find project
- Search projects
- Update project
- Start project
- Cancel project

#### 1.2.2 Project Application

- Search jobseekers who have applied
- Accept jobseeker's application
- Reject jobseeker's application

## 2. User Flow

### 2.1 Recruiter Flow
```xml
                               +----------------------+
                               |   Actor: Recruiter   |
                               +----------------------+
                          /             |                \
                        /               |                 \
                      v                 v                  v
             [Create project]   [View list of projects]   [Edit project detail]
                      |                                           |
                      |                                           |
                      v                                           v
           [View list of applications]                      [Cancel project]
                      |
                      v
         [Accept / Reject applications]
                      |
                      v
     [Start project when condition met]

```

### 2.2 Jobseeker Flow
```xml
                +-------------------+
                | Actor: Jobseeker |
                +-------------------+
            /                         \
            v                           v
[View list of projects]        [View my applications]
            |
            v
[View project details]
            |
            v
    [Apply to project]
