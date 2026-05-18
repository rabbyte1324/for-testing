-- // Create Changelog

-- Default DDL for changelog table that will keep
-- a record of the migrations that have been run.

-- You can modify this to suit your database before
-- running your first migration.

-- BigInteger and String compatible fields respectively.

--
-- Data project_application
--
CREATE TABLE project_application (
    project_application_id CHAR(36) PRIMARY KEY COMMENT 'Unique identifier for the project application',
    project_id CHAR(36) NOT NULL COMMENT 'Identifier for the project',
    jobseeker_id CHAR(36) NOT NULL COMMENT 'Identifier for the jobseeker',
    message TEXT NOT NULL COMMENT 'Message from the jobseeker regarding the project',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '1: PENDING, 2: ACCEPTED, 3: REJECTED',
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Timestamp when the project application was created',
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Timestamp when the project application was last updated',
    UNIQUE KEY unique_project_jobseeker (project_id, jobseeker_id),
    INDEX idx_project_id (project_id),
    INDEX idx_jobseeker_id (jobseeker_id),
    INDEX idx_status (status),
    INDEX idx_created_at (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- //@UNDO
-- Ideally, you would be able to use the rollback command, but if a mistake is made during migration and a drop occurs, it could cause a major accident.
-- For this reason, the command should normally be commented out. If a rollback is necessary, you would want to uncomment it and execute it.
-- DROP TABLE `project_application`;
