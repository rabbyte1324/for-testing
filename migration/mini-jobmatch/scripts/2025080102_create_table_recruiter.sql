-- // Create Changelog

-- Default DDL for changelog table that will keep
-- a record of the migrations that have been run.

-- You can modify this to suit your database before
-- running your first migration.

-- BigInteger and String compatible fields respectively.

--
-- Data recruiter
--
CREATE TABLE recruiter (
    recruiter_id CHAR(36) PRIMARY KEY COMMENT 'Unique identifier for the recruiter',
    email TEXT NOT NULL COMMENT 'Encrypted email address of the recruiter',
    email_hash VARCHAR(128) NOT NULL UNIQUE COMMENT 'Hashed email address of the recruiter by SHA-512',
    phone TEXT COMMENT 'Encrypted phone number of the recruiter',
    company_name VARCHAR(255) NOT NULL COMMENT 'Name of the company associated with the recruiter',
    representation_name VARCHAR(255) COMMENT 'Name of the representative for the recruiter',
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Timestamp when the recruiter was created',
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Timestamp when the recruiter was last updated',
    INDEX idx_created_at (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- //@UNDO
-- Ideally, you would be able to use the rollback command, but if a mistake is made during migration and a drop occurs, it could cause a major accident.
-- For this reason, the command should normally be commented out. If a rollback is necessary, you would want to uncomment it and execute it.
-- DROP TABLE `recruiter`;