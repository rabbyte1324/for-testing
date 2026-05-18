-- // Create Changelog

-- Default DDL for changelog table that will keep
-- a record of the migrations that have been run.

-- You can modify this to suit your database before
-- running your first migration.

-- BigInteger and String compatible fields respectively.

--
-- Data project
--
CREATE TABLE project (
    project_id CHAR(36) PRIMARY KEY COMMENT 'Unique identifier for the project',
    recruiter_id CHAR(36) NOT NULL COMMENT 'Identifier for the recruiter',
    title VARCHAR(200) NOT NULL COMMENT 'Title of the project',
    description TEXT NOT NULL COMMENT 'Description of the project',
    requirement TEXT NOT NULL COMMENT 'Requirement for the project',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '1: OPEN, 2: IN_PROGRESS, 3: CANCELED',
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Timestamp when the project was created',
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Timestamp when the project was last updated',
    INDEX idx_recruiter_id (recruiter_id),
    INDEX idx_status (status),
    INDEX idx_created_at (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- //@UNDO
-- Ideally, you would be able to use the rollback command, but if a mistake is made during migration and a drop occurs, it could cause a major accident.
-- For this reason, the command should normally be commented out. If a rollback is necessary, you would want to uncomment it and execute it.
-- DROP TABLE `project`;
