# 📘 Development Requirements: Chapter 4 - DDL Definition

```sql
USE mini_jobmatch;

-- Database DDL for MiniJobMatch Core API

-- Recruiter table
CREATE TABLE recruiter
(
    recruiter_id        CHAR(36) PRIMARY KEY COMMENT 'Unique identifier for the recruiter',
    email               TEXT         NOT NULL COMMENT 'Encrypted email address of the recruiter',
    email_hash          VARCHAR(128) NOT NULL UNIQUE COMMENT 'Hashed email address of the recruiter by SHA-512',
    phone               TEXT COMMENT 'Encrypted phone number of the recruiter',
    company_name        VARCHAR(255) NOT NULL COMMENT 'Name of the company associated with the recruiter',
    representation_name VARCHAR(255) COMMENT 'Name of the representative for the recruiter',
    created_at          DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Timestamp when the recruiter was created',
    updated_at          DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Timestamp when the recruiter was last updated',
    INDEX idx_created_at (created_at)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;

-- Jobseeker table
CREATE TABLE jobseeker
(
    jobseeker_id  CHAR(36) PRIMARY KEY COMMENT 'Unique identifier for the jobseeker',
    email          TEXT         NOT NULL COMMENT 'Encrypted email address of the jobseeker',
    email_hash     VARCHAR(128) NOT NULL UNIQUE COMMENT 'Hashed email address of the jobseeker by SHA-512',
    phone          TEXT COMMENT 'Encrypted phone number of the jobseeker',
    name           TEXT         NOT NULL COMMENT 'Encrypted full name of the jobseeker',
    gender         TINYINT COMMENT '1: FEMALE, 2: MALE, 3: OTHER',
    birthday       DATE COMMENT 'Date of birth of the jobseeker',
    street         TEXT COMMENT 'Encrypted street address of the jobseeker',
    city           TEXT COMMENT 'Encrypted city of residence of the jobseeker',
    sns_link       VARCHAR(50) COMMENT 'Media id associated with the jobseeker',
    follower_count INT UNSIGNED          DEFAULT 0 COMMENT 'Number of followers the jobseeker has',
    created_at     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Timestamp when the jobseeker was created',
    updated_at     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Timestamp when the jobseeker was last updated',
    INDEX idx_follower_count (follower_count),
    INDEX idx_created_at (created_at)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;

-- Project table
CREATE TABLE project
(
    project_id   CHAR(36) PRIMARY KEY COMMENT 'Unique identifier for the project',
    recruiter_id CHAR(36)     NOT NULL COMMENT 'Identifier for the recruiter',
    title        VARCHAR(200) NOT NULL COMMENT 'Title of the project',
    description  TEXT         NOT NULL COMMENT 'Description of the project',
    requirement  TEXT         NOT NULL COMMENT 'Requirement for the project',
    status       TINYINT      NOT NULL DEFAULT 1 COMMENT '1: OPEN, 2: IN_PROGRESS, 3: CANCELED',
    created_at   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Timestamp when the project was created',
    updated_at   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Timestamp when the project was last updated',
    INDEX idx_recruiter_id (recruiter_id),
    INDEX idx_status (status),
    INDEX idx_created_at (created_at)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;

-- Project Application table
CREATE TABLE project_application
(
    project_application_id CHAR(36) PRIMARY KEY COMMENT 'Unique identifier for the project application',
    project_id             CHAR(36) NOT NULL COMMENT 'Identifier for the project',
    jobseeker_id          CHAR(36) NOT NULL COMMENT 'Identifier for the jobseeker',
    message                TEXT     NOT NULL COMMENT 'Message from the jobseeker regarding the project',
    status                 TINYINT  NOT NULL DEFAULT 1 COMMENT '1: PENDING, 2: ACCEPTED, 3: REJECTED',
    created_at             DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Timestamp when the project application was created',
    updated_at             DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Timestamp when the project application was last updated',
    UNIQUE KEY unique_project_jobseeker (project_id, jobseeker_id),
    INDEX idx_project_id (project_id),
    INDEX idx_jobseeker_id (jobseeker_id),
    INDEX idx_status (status),
    INDEX idx_created_at (created_at)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;
```
