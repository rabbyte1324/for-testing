-- // Create Changelog

-- Default DDL for changelog table that will keep
-- a record of the migrations that have been run.

-- You can modify this to suit your database before
-- running your first migration.

-- BigInteger and String compatible fields respectively.

--
-- Data jobseeker
--
CREATE TABLE jobseeker (
    jobseeker_id CHAR(36) PRIMARY KEY COMMENT 'Unique identifier for the jobseeker',
    email TEXT NOT NULL COMMENT 'Encrypted email address of the jobseeker',
    email_hash VARCHAR(128) NOT NULL UNIQUE COMMENT 'Hashed email address of the jobseeker by SHA-512',
    phone TEXT COMMENT 'Encrypted phone number of the jobseeker',
    name TEXT NOT NULL COMMENT 'Encrypted full name of the jobseeker',
    gender TINYINT COMMENT '1: FEMALE, 2: MALE, 3: OTHER',
    birthday DATE COMMENT 'Date of birth of the jobseeker',
    street TEXT COMMENT 'Encrypted street address of the jobseeker',
    city TEXT COMMENT 'Encrypted city of residence of the jobseeker',
    sns_link TEXT COMMENT 'SNS link associated with the jobseeker',
    follower_count INT UNSIGNED DEFAULT 0 COMMENT 'Number of followers the jobseeker has',
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Timestamp when the jobseeker was created',
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Timestamp when the jobseeker was last updated',
    INDEX idx_follower_count (follower_count),
    INDEX idx_created_at (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- //@UNDO
-- Ideally, you would be able to use the rollback command, but if a mistake is made during migration and a drop occurs, it could cause a major accident.
-- For this reason, the command should normally be commented out. If a rollback is necessary, you would want to uncomment it and execute it.
-- DROP TABLE `jobseeker`;
