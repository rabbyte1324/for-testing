# 📘 Business Requirements: Chapter 1 — Core Concepts of the MiniJobMatch System

*Understanding this chapter is required before reading any API or database specifications.*

## 1. Overview

In step 1 training, trainee is required to create APIs for the MiniJobMatch product. MiniJobMatch is a platform that matches **Recruiters** (companies or hiring managers) with **Jobseekers** who are looking for freelance jobs. This chapter introduces all essential concepts, roles, rules, and workflows needed to understand the system.

## 2. User Roles

The system supports **two primary user types**. Understanding their responsibilities is key to understanding all APIs and business rules.

### 2.1 Recruiter (Brand/Company)

Recruiters are businesses or hiring managers who want to hire for freelance projects.

**They can:**

- Create projects
- Edit project details
- View and manage applications
- Accept or reject jobseeker applications
- Start a project (once ready)
- Cancel a project (under conditions)

### 2.2 Jobseeker

Jobseekers are professionals who apply to freelance projects created by recruiters.

**They can:**

- Browse open projects
- View project details
- Apply to a project
- Track the status of their applications

## 3. Project Lifecycle

Projects move through multiple stages. Understanding these statuses helps trainees reason about API rules and guards.

### 3.1 Project Status

| Status          | Meaning                                            |
| --------------- | -------------------------------------------------- |
| **open**        | The project is accepting applications              |
| **in_progress** | The project has started; jobseeker(s) selected    |
| **canceled**    | The project is stopped; no further actions allowed |

### 3.2 Application Status

An Application is a request submitted by an Jobseeker to join a Project created by an Recruiter.

| Status       | Meaning                        |
| ------------ | ------------------------------ |
| **pending**  | Waiting for recruiter decision |
| **accepted** | Jobseeker selected            |
| **rejected** | Jobseeker not selected        |
