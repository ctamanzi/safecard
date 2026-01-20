-- SafeCard EMR - MySQL Database Schema v3.0
-- Centralized National EMR with Smart-Card Assisted Access
-- Created: December 23, 2025

SET FOREIGN_KEY_CHECKS = 0;

-- ============================================================================
-- 1. CORE SYSTEM TABLES
-- ============================================================================

-- FacilityType: Categorizes different types of healthcare facilities
CREATE TABLE IF NOT EXISTS facility_type (
    facility_type_id INT AUTO_INCREMENT PRIMARY KEY,
    type_name VARCHAR(50) NOT NULL UNIQUE,
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO facility_type (type_name, description) VALUES
('GOV_HOSP', 'Government Hospital'),
('PRIVATE_HOSP', 'Private Hospital'),
('PRIV_CLINIC', 'Private Clinic'),
('HC_IV', 'Health Center Level IV (Government)'),
('PHARMACY', 'Pharmacy (Phase 2)'),
('LABORATORY', 'Standalone Laboratory (Phase 2)'),
('IMAGING', 'Imaging/Radiology Center (Phase 2)');

-- Facility: Registered healthcare facilities that can access the system
CREATE TABLE IF NOT EXISTS facility (
    facility_id VARCHAR(36) PRIMARY KEY,
    facility_name VARCHAR(255) NOT NULL,
    facility_type_id INT NOT NULL,
    ownership_type ENUM('PUBLIC', 'PRIVATE_FOR_PROFIT', 'PRIVATE_NOT_FOR_PROFIT', 'NGO') DEFAULT 'PUBLIC',
    moh_code VARCHAR(50),
    district VARCHAR(100),
    region VARCHAR(100),
    
    -- Licensing
    license_number VARCHAR(100),
    license_issuer VARCHAR(100),
    license_valid_from DATE,
    license_valid_to DATE,
    
    -- Contact
    contact_person VARCHAR(255),
    phone VARCHAR(20),
    email VARCHAR(100),
    physical_address TEXT,
    
    -- System Status
    status ENUM('PENDING_APPROVAL', 'ACTIVE', 'SUSPENDED', 'REVOKED') DEFAULT 'PENDING_APPROVAL',
    
    -- Metadata
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    approved_at TIMESTAMP NULL,
    approved_by VARCHAR(36),
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    FOREIGN KEY (facility_type_id) REFERENCES facility_type(facility_type_id),
    INDEX idx_status (status),
    INDEX idx_district (district)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Device: Desktop/mobile devices that connect to the system
CREATE TABLE IF NOT EXISTS device (
    device_id VARCHAR(36) PRIMARY KEY,
    facility_id VARCHAR(36) NOT NULL,
    device_name VARCHAR(255),
    device_type ENUM('DESKTOP', 'MOBILE', 'TABLET') DEFAULT 'DESKTOP',
    os VARCHAR(50),
    hardware_id VARCHAR(100) UNIQUE,
    status ENUM('ACTIVE', 'SUSPENDED', 'INACTIVE') DEFAULT 'ACTIVE',
    last_seen_at TIMESTAMP NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (facility_id) REFERENCES facility(facility_id),
    INDEX idx_facility (facility_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================================
-- 2. USER & ROLE MANAGEMENT
-- ============================================================================

-- Role: Predefined system roles with permissions
CREATE TABLE IF NOT EXISTS role (
    role_id VARCHAR(36) PRIMARY KEY,
    role_name VARCHAR(100) NOT NULL UNIQUE,
    description TEXT,
    is_clinical BOOLEAN DEFAULT FALSE,
    is_admin BOOLEAN DEFAULT FALSE,
    is_technical BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO role (role_id, role_name, description, is_clinical, is_admin, is_technical) VALUES
('role-001', 'SYSTEM_ADMIN', 'Central system administrator (no clinical access)', FALSE, TRUE, TRUE),
('role-002', 'HOSPITAL_ADMIN', 'Facility administrator (manage users, view facility data)', FALSE, TRUE, FALSE),
('role-003', 'DOCTOR', 'Clinical doctor (full clinical read/write)', TRUE, FALSE, FALSE),
('role-004', 'NURSE', 'Nurse (limited clinical read/write)', TRUE, FALSE, FALSE),
('role-005', 'RECORDS_OFFICER', 'Medical records and patient registration', FALSE, FALSE, FALSE),
('role-006', 'PHARMACIST', 'Pharmacist (view meds/allergies, record dispense)', TRUE, FALSE, FALSE),
('role-007', 'LAB_TECH', 'Lab technician (upload results)', TRUE, FALSE, FALSE),
('role-008', 'RADIOLOGIST', 'Radiologist (upload imaging reports)', TRUE, FALSE, FALSE),
('role-009', 'OTHER_STAFF', 'Other staff (reception, limited access)', FALSE, FALSE, FALSE),
('role-010', 'READ_ONLY_AUDITOR', 'Auditor (read-only access to logs)', FALSE, FALSE, FALSE);

-- RoleFacilityType: Maps which roles can work at which facility types
CREATE TABLE IF NOT EXISTS role_facility_type (
    role_facility_type_id INT AUTO_INCREMENT PRIMARY KEY,
    role_id VARCHAR(36) NOT NULL,
    facility_type_id INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (role_id) REFERENCES role(role_id),
    FOREIGN KEY (facility_type_id) REFERENCES facility_type(facility_type_id),
    UNIQUE KEY unique_role_facility (role_id, facility_type_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Populate role-facility mappings
INSERT INTO role_facility_type (role_id, facility_type_id) 
SELECT r.role_id, ft.facility_type_id 
FROM role r, facility_type ft 
WHERE r.role_name IN ('SYSTEM_ADMIN', 'READ_ONLY_AUDITOR')
ON DUPLICATE KEY UPDATE role_facility_type_id = LAST_INSERT_ID(role_facility_type_id);

-- User: System users
CREATE TABLE IF NOT EXISTS user (
    user_id VARCHAR(36) PRIMARY KEY,
    facility_id VARCHAR(36) NOT NULL,
    username VARCHAR(100) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    full_name VARCHAR(255) NOT NULL,
    email VARCHAR(100),
    phone VARCHAR(20),
    
    status ENUM('ACTIVE', 'SUSPENDED', 'LOCKED', 'INACTIVE') DEFAULT 'ACTIVE',
    
    -- Last access tracking
    last_login_at TIMESTAMP NULL,
    last_password_change TIMESTAMP NULL,
    failed_login_attempts INT DEFAULT 0,
    
    -- Metadata
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    created_by VARCHAR(36),
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    FOREIGN KEY (facility_id) REFERENCES facility(facility_id),
    INDEX idx_status (status),
    INDEX idx_facility (facility_id),
    INDEX idx_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- UserRole: Junction table for many-to-many user-role relationship
CREATE TABLE IF NOT EXISTS user_role (
    user_role_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id VARCHAR(36) NOT NULL,
    role_id VARCHAR(36) NOT NULL,
    assigned_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    assigned_by VARCHAR(36),
    FOREIGN KEY (user_id) REFERENCES user(user_id) ON DELETE CASCADE,
    FOREIGN KEY (role_id) REFERENCES role(role_id),
    UNIQUE KEY unique_user_role (user_id, role_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================================
-- 3. PATIENT & MEDICAL RECORDS
-- ============================================================================

-- Patient: Central patient registry (national)
CREATE TABLE IF NOT EXISTS patient (
    patient_id VARCHAR(36) PRIMARY KEY,
    national_id VARCHAR(100) UNIQUE,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    date_of_birth DATE,
    gender ENUM('MALE', 'FEMALE', 'OTHER') NOT NULL,
    blood_group VARCHAR(10),
    
    -- Contact
    phone VARCHAR(20),
    email VARCHAR(100),
    physical_address TEXT,
    
    -- Emergency Contact
    emergency_contact_name VARCHAR(255),
    emergency_contact_phone VARCHAR(20),
    emergency_contact_relationship VARCHAR(50),
    
    -- Clinical flags
    known_allergies TEXT,
    chronic_conditions TEXT,
    
    -- Card issued?
    card_issued BOOLEAN DEFAULT FALSE,
    card_id VARCHAR(100) UNIQUE,
    card_issued_date TIMESTAMP NULL,
    card_issuing_facility_id VARCHAR(36),
    
    -- Registration facility (first registration)
    registering_facility_id VARCHAR(36),
    
    -- Metadata
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    FOREIGN KEY (card_issuing_facility_id) REFERENCES facility(facility_id),
    FOREIGN KEY (registering_facility_id) REFERENCES facility(facility_id),
    INDEX idx_national_id (national_id),
    INDEX idx_last_name (last_name),
    INDEX idx_card_id (card_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Encounter: Clinical encounters/visits by patients
CREATE TABLE IF NOT EXISTS encounter (
    encounter_id VARCHAR(36) PRIMARY KEY,
    patient_id VARCHAR(36) NOT NULL,
    facility_id VARCHAR(36) NOT NULL,
    user_id VARCHAR(36) NOT NULL,
    
    -- Visit info
    encounter_type ENUM('OUTPATIENT', 'INPATIENT', 'EMERGENCY', 'TELECONSULT') DEFAULT 'OUTPATIENT',
    encounter_datetime TIMESTAMP NOT NULL,
    
    -- Clinical info
    chief_complaint TEXT,
    examination_findings TEXT,
    diagnosis VARCHAR(255),
    diagnosis_icd10 VARCHAR(20),
    diagnosis_confirmed BOOLEAN DEFAULT FALSE,
    
    -- Treatment
    treatment_plan TEXT,
    medications TEXT,
    
    -- Follow-up
    follow_up_period VARCHAR(50),
    follow_up_location VARCHAR(255),
    
    -- Referral
    referred_to_facility_id VARCHAR(36),
    referral_reason TEXT,
    
    -- Metadata
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    created_by VARCHAR(36),
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    updated_by VARCHAR(36),
    
    FOREIGN KEY (patient_id) REFERENCES patient(patient_id),
    FOREIGN KEY (facility_id) REFERENCES facility(facility_id),
    FOREIGN KEY (user_id) REFERENCES user(user_id),
    FOREIGN KEY (referred_to_facility_id) REFERENCES facility(facility_id),
    INDEX idx_patient (patient_id),
    INDEX idx_facility (facility_id),
    INDEX idx_encounter_datetime (encounter_datetime)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- EncounterNote: Detailed notes for each encounter (nurse, follow-ups, etc.)
CREATE TABLE IF NOT EXISTS encounter_note (
    note_id VARCHAR(36) PRIMARY KEY,
    encounter_id VARCHAR(36) NOT NULL,
    note_type ENUM('CLINICAL', 'NURSING', 'VITAL_SIGNS', 'LAB_RESULT', 'IMAGING', 'FOLLOW_UP', 'OTHER') DEFAULT 'CLINICAL',
    user_id VARCHAR(36) NOT NULL,
    note_text TEXT,
    
    -- Vitals (if applicable)
    temperature_c DECIMAL(5,2),
    systolic_bp INT,
    diastolic_bp INT,
    heart_rate INT,
    respiratory_rate INT,
    oxygen_saturation INT,
    weight_kg DECIMAL(6,2),
    height_cm INT,
    
    -- Metadata
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    FOREIGN KEY (encounter_id) REFERENCES encounter(encounter_id) ON DELETE CASCADE,
    FOREIGN KEY (user_id) REFERENCES user(user_id),
    INDEX idx_encounter (encounter_id),
    INDEX idx_note_type (note_type)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Medication: Patient medications/prescriptions
CREATE TABLE IF NOT EXISTS medication (
    medication_id VARCHAR(36) PRIMARY KEY,
    encounter_id VARCHAR(36),
    patient_id VARCHAR(36) NOT NULL,
    
    drug_name VARCHAR(255) NOT NULL,
    strength VARCHAR(100),
    unit VARCHAR(50),
    frequency VARCHAR(100),
    duration VARCHAR(100),
    route ENUM('ORAL', 'IM', 'IV', 'TOPICAL', 'INHALATION', 'OTHER') DEFAULT 'ORAL',
    
    prescribed_by VARCHAR(36),
    prescribed_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    start_date DATE,
    end_date DATE,
    
    status ENUM('ACTIVE', 'COMPLETED', 'DISCONTINUED') DEFAULT 'ACTIVE',
    
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    FOREIGN KEY (encounter_id) REFERENCES encounter(encounter_id),
    FOREIGN KEY (patient_id) REFERENCES patient(patient_id),
    INDEX idx_patient (patient_id),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Allergy: Patient allergies
CREATE TABLE IF NOT EXISTS allergy (
    allergy_id VARCHAR(36) PRIMARY KEY,
    patient_id VARCHAR(36) NOT NULL,
    
    substance_name VARCHAR(255) NOT NULL,
    severity ENUM('MILD', 'MODERATE', 'SEVERE', 'ANAPHYLAXIS') DEFAULT 'MODERATE',
    reaction_description TEXT,
    
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    
    FOREIGN KEY (patient_id) REFERENCES patient(patient_id) ON DELETE CASCADE,
    INDEX idx_patient (patient_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ChronicCondition: Patient chronic diseases/conditions
CREATE TABLE IF NOT EXISTS chronic_condition (
    condition_id VARCHAR(36) PRIMARY KEY,
    patient_id VARCHAR(36) NOT NULL,
    
    condition_name VARCHAR(255) NOT NULL,
    icd10_code VARCHAR(20),
    diagnosis_date DATE,
    status ENUM('ACTIVE', 'RESOLVED', 'REMISSION') DEFAULT 'ACTIVE',
    
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    FOREIGN KEY (patient_id) REFERENCES patient(patient_id) ON DELETE CASCADE,
    INDEX idx_patient (patient_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================================
-- 4. SMART CARD OPERATIONS
-- ============================================================================

-- CardIssueLog: Record of all card issuances
CREATE TABLE IF NOT EXISTS card_issue_log (
    card_log_id VARCHAR(36) PRIMARY KEY,
    patient_id VARCHAR(36) NOT NULL,
    card_id VARCHAR(100) NOT NULL UNIQUE,
    
    issuing_facility_id VARCHAR(36) NOT NULL,
    issued_by_user_id VARCHAR(36) NOT NULL,
    
    card_serial_number VARCHAR(100),
    issue_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    expiry_date DATE,
    
    status ENUM('ISSUED', 'ACTIVATED', 'LOST', 'DAMAGED', 'CANCELLED') DEFAULT 'ISSUED',
    
    FOREIGN KEY (patient_id) REFERENCES patient(patient_id),
    FOREIGN KEY (issuing_facility_id) REFERENCES facility(facility_id),
    FOREIGN KEY (issued_by_user_id) REFERENCES user(user_id),
    INDEX idx_patient (patient_id),
    INDEX idx_card_id (card_id),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- CardReadLog: Record of all smart card reads (audit trail)
CREATE TABLE IF NOT EXISTS card_read_log (
    read_log_id VARCHAR(36) PRIMARY KEY,
    patient_id VARCHAR(36) NOT NULL,
    card_id VARCHAR(100),
    
    facility_id VARCHAR(36) NOT NULL,
    user_id VARCHAR(36),
    device_id VARCHAR(36),
    
    read_datetime TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    data_accessed TEXT,
    
    FOREIGN KEY (patient_id) REFERENCES patient(patient_id),
    FOREIGN KEY (facility_id) REFERENCES facility(facility_id),
    FOREIGN KEY (user_id) REFERENCES user(user_id),
    FOREIGN KEY (device_id) REFERENCES device(device_id),
    INDEX idx_patient (patient_id),
    INDEX idx_facility (facility_id),
    INDEX idx_read_datetime (read_datetime)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- CardWriteLog: Record of all smart card writes (audit trail)
CREATE TABLE IF NOT EXISTS card_write_log (
    write_log_id VARCHAR(36) PRIMARY KEY,
    patient_id VARCHAR(36) NOT NULL,
    card_id VARCHAR(100),
    
    facility_id VARCHAR(36) NOT NULL,
    user_id VARCHAR(36),
    device_id VARCHAR(36),
    
    write_datetime TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    data_updated TEXT,
    encounter_id VARCHAR(36),
    
    FOREIGN KEY (patient_id) REFERENCES patient(patient_id),
    FOREIGN KEY (facility_id) REFERENCES facility(facility_id),
    FOREIGN KEY (user_id) REFERENCES user(user_id),
    FOREIGN KEY (device_id) REFERENCES device(device_id),
    FOREIGN KEY (encounter_id) REFERENCES encounter(encounter_id),
    INDEX idx_patient (patient_id),
    INDEX idx_facility (facility_id),
    INDEX idx_write_datetime (write_datetime)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================================
-- 5. SYNC & QUEUE MANAGEMENT
-- ============================================================================

-- SyncQueue: Offline encounters waiting to sync to national EMR
CREATE TABLE IF NOT EXISTS sync_queue (
    queue_id VARCHAR(36) PRIMARY KEY,
    facility_id VARCHAR(36) NOT NULL,
    device_id VARCHAR(36),
    user_id VARCHAR(36),
    
    -- Entity being synced
    entity_type ENUM('PATIENT', 'ENCOUNTER', 'MEDICATION', 'ALLERGY', 'NOTE') DEFAULT 'ENCOUNTER',
    entity_id VARCHAR(36) NOT NULL,
    
    -- Queue status
    status ENUM('PENDING', 'SYNCING', 'SYNCED', 'FAILED', 'CONFLICT') DEFAULT 'PENDING',
    
    -- Data payload
    payload JSON,
    
    -- Sync metadata
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    synced_at TIMESTAMP NULL,
    last_sync_attempt TIMESTAMP NULL,
    sync_attempts INT DEFAULT 0,
    error_message TEXT,
    
    FOREIGN KEY (facility_id) REFERENCES facility(facility_id),
    FOREIGN KEY (device_id) REFERENCES device(device_id),
    FOREIGN KEY (user_id) REFERENCES user(user_id),
    INDEX idx_status (status),
    INDEX idx_facility (facility_id),
    INDEX idx_created_at (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- SyncConflict: Tracks conflicts resolved during sync
CREATE TABLE IF NOT EXISTS sync_conflict (
    conflict_id VARCHAR(36) PRIMARY KEY,
    queue_id VARCHAR(36),
    
    entity_type VARCHAR(50),
    entity_id VARCHAR(36),
    
    -- Conflicting versions
    local_version JSON,
    remote_version JSON,
    
    -- Resolution
    resolution_strategy ENUM('LOCAL_WINS', 'REMOTE_WINS', 'MANUAL_MERGE') DEFAULT 'REMOTE_WINS',
    resolved_version JSON,
    resolved_by_user_id VARCHAR(36),
    resolved_at TIMESTAMP,
    
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    
    FOREIGN KEY (queue_id) REFERENCES sync_queue(queue_id),
    INDEX idx_entity (entity_type, entity_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================================
-- 6. AUDIT & COMPLIANCE
-- ============================================================================

-- AuditLog: Comprehensive audit trail of all system access
CREATE TABLE IF NOT EXISTS audit_log (
    audit_log_id VARCHAR(36) PRIMARY KEY,
    user_id VARCHAR(36),
    facility_id VARCHAR(36),
    device_id VARCHAR(36),
    
    action_type ENUM('LOGIN', 'LOGOUT', 'PATIENT_VIEW', 'PATIENT_CREATE', 'PATIENT_UPDATE', 
                     'ENCOUNTER_CREATE', 'ENCOUNTER_UPDATE', 'ENCOUNTER_DELETE',
                     'CARD_READ', 'CARD_WRITE', 'USER_CREATE', 'USER_DELETE', 
                     'FACILITY_APPROVE', 'FACILITY_SUSPEND', 'SYNC_START', 'SYNC_COMPLETE',
                     'DATA_EXPORT', 'SETTINGS_CHANGE', 'OTHER') NOT NULL,
    
    entity_type VARCHAR(50),
    entity_id VARCHAR(36),
    
    -- Details
    description TEXT,
    old_value JSON,
    new_value JSON,
    
    -- Status
    success BOOLEAN DEFAULT TRUE,
    error_message TEXT,
    
    -- Metadata
    action_datetime TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    ip_address VARCHAR(45),
    
    FOREIGN KEY (user_id) REFERENCES user(user_id),
    FOREIGN KEY (facility_id) REFERENCES facility(facility_id),
    FOREIGN KEY (device_id) REFERENCES device(device_id),
    INDEX idx_user (user_id),
    INDEX idx_facility (facility_id),
    INDEX idx_action_type (action_type),
    INDEX idx_action_datetime (action_datetime),
    INDEX idx_entity (entity_type, entity_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================================
-- 7. SYSTEM CONFIGURATION & SETTINGS
-- ============================================================================

-- SystemConfig: Global system settings
CREATE TABLE IF NOT EXISTS system_config (
    config_id INT AUTO_INCREMENT PRIMARY KEY,
    config_key VARCHAR(100) NOT NULL UNIQUE,
    config_value VARCHAR(500),
    description TEXT,
    config_type ENUM('STRING', 'NUMBER', 'BOOLEAN', 'JSON') DEFAULT 'STRING',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO system_config (config_key, config_value, description, config_type) VALUES
('system_name', 'SafeCard EMR', 'System name', 'STRING'),
('system_version', '3.0.0', 'Current system version', 'STRING'),
('default_language', 'en', 'Default UI language', 'STRING'),
('offline_sync_interval_minutes', '5', 'Background sync check interval', 'NUMBER'),
('card_read_timeout_seconds', '5', 'Card read operation timeout', 'NUMBER'),
('failed_login_lock_threshold', '5', 'Attempts before account lock', 'NUMBER'),
('password_expiry_days', '90', 'Password expiration period', 'NUMBER'),
('audit_log_retention_days', '365', 'How long to keep audit logs', 'NUMBER');

-- ============================================================================
-- 8. CROSS-FACILITY DATA SHARING (for future reference)
-- ============================================================================

-- Note: Cross-facility access is controlled by RBAC at the application level.
-- When a DOCTOR at Hospital B queries for a patient, the application:
-- 1. Loads the patient record from the central database
-- 2. Filters clinical data based on DOCTOR role permissions
-- 3. Logs the access in AuditLog with facility_id = Hospital B
--
-- No separate table needed; rely on Role + AuditLog.

SET FOREIGN_KEY_CHECKS = 1;

-- ============================================================================
-- 9. INDEXES FOR PERFORMANCE
-- ============================================================================

-- Optimize common queries
ALTER TABLE encounter ADD INDEX idx_patient_date (patient_id, encounter_datetime DESC);
ALTER TABLE encounter_note ADD INDEX idx_encounter_note_type (encounter_id, note_type);
ALTER TABLE medication ADD INDEX idx_patient_status (patient_id, status);
ALTER TABLE user ADD INDEX idx_facility_username (facility_id, username);
ALTER TABLE sync_queue ADD INDEX idx_facility_status (facility_id, status);
ALTER TABLE audit_log ADD INDEX idx_facility_action (facility_id, action_type, action_datetime DESC);

-- ============================================================================
-- 10. VIEWS FOR COMMON QUERIES
-- ============================================================================

-- Latest patient encounters per facility
CREATE OR REPLACE VIEW vw_latest_encounters AS
SELECT 
    p.patient_id,
    p.first_name,
    p.last_name,
    f.facility_name,
    e.encounter_datetime,
    e.diagnosis,
    e.treatment_plan
FROM patient p
JOIN encounter e ON p.patient_id = e.patient_id
JOIN facility f ON e.facility_id = f.facility_id
WHERE e.encounter_id = (
    SELECT encounter_id FROM encounter e2 
    WHERE e2.patient_id = p.patient_id 
    ORDER BY e2.encounter_datetime DESC LIMIT 1
);

-- User access by facility
CREATE OR REPLACE VIEW vw_user_facility_access AS
SELECT 
    u.user_id,
    u.full_name,
    u.username,
    f.facility_name,
    GROUP_CONCAT(r.role_name SEPARATOR ', ') as roles,
    u.status,
    u.last_login_at
FROM user u
JOIN facility f ON u.facility_id = f.facility_id
LEFT JOIN user_role ur ON u.user_id = ur.user_id
LEFT JOIN role r ON ur.role_id = r.role_id
GROUP BY u.user_id, f.facility_id;

-- Sync queue status summary
CREATE OR REPLACE VIEW vw_sync_queue_summary AS
SELECT 
    facility_id,
    COUNT(*) as total_pending,
    SUM(CASE WHEN status = 'PENDING' THEN 1 ELSE 0 END) as pending_count,
    SUM(CASE WHEN status = 'SYNCING' THEN 1 ELSE 0 END) as syncing_count,
    SUM(CASE WHEN status = 'FAILED' THEN 1 ELSE 0 END) as failed_count,
    SUM(CASE WHEN status = 'CONFLICT' THEN 1 ELSE 0 END) as conflict_count
FROM sync_queue
WHERE status != 'SYNCED'
GROUP BY facility_id;

-- ============================================================================
-- DONE: Schema ready for implementation
-- ============================================================================

