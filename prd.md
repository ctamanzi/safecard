# SafeCard EMR Desktop Application – Product Requirements Document (PRD)

## 1. Overview

SafeCard EMR is a Java Swing–based desktop application for Ugandan healthcare facilities, connected to a MySQL backend and integrated with chip‑embedded smart cards. The application supports offline and online workflows:

- **Offline:** Read/write essential patient data to the smart card in plain `.txt` format.
- **Online:** Sync local and card data with a secured cloud MySQL database when internet is available.

The system targets multiple hospitals registered on a centralized platform. Patients present SafeCards at any participating facility; providers read/update information, and the central database maintains consistency without relying on paper records.


## 2. MVP Scope (Final Year Project)

### In‑Scope
- Java Swing desktop app (JDK 8+/JRE) with MySQL backend.
- Smart card reader integration simulated via:
  - File-based `.txt` card representation; or
  - A smart card API wrapper (if available in lab environment).
- Core roles and workflows:
  - System Admin
  - Hospital Admin
  - Healthcare Provider (Doctor/Nurse)
  - Read‑only Patient view (on screen, driven by provider)
- Card and server data model limited to essential fields.
- Basic appointment scheduling.
- Simple billing record capture (no complex insurance logic).
- Basic audit logging (who accessed/edited which patient and when).

### Out‑of‑Scope (For MVP)
- Full insurance claim integration with external insurers.
- Advanced analytics dashboards.
- Decision support (DDI/allergy alert engines).
- Web or mobile clients.


## 3. System Roles and Permissions

### 3.1 System Admin (Central Platform)
- Registers hospitals and assigns **FACILITY_CODE**.
- Manages global user roles and high-level configuration.
- Views system-wide logs (for demo: within a single database instance).

**Key Permissions**
- Create/read/update/delete (CRUD) hospitals.
- Create and deactivate user accounts.
- View audit logs.
- Configure basic system parameters (e.g., default sync intervals).


### 3.2 Hospital Admin
- Manages local staff accounts and basic facility data.
- Monitors activity at the facility.

**Key Permissions**
- CRUD users within own facility only.
- View facility-level logs and basic statistics (e.g., number of visits per day).
- View but not edit clinical data.


### 3.3 Healthcare Provider (Doctor/Nurse)
- Front‑line user handling patients.

**Key Permissions**
- Search and open patient records via:
  - Smart card (`.txt` file) read.
  - NIN or CARD_ID lookup in MySQL.
- Create/edit:
  - Visits (LAST_DIAGNOSIS, LAST_VISIT, CHRONIC_CONDITIONS updates).
  - Basic appointments.
- Write changes back to card (`.txt`) and mark for sync.


### 3.4 Patient (Indirect User)
- No login.
- Interacts through the card and provider interface.

**Effective Permissions**
- View own record on provider’s screen (read‑only).
- Request card re‑issuance if lost.


## 4. Data Model

### 4.1 Smart Card `.txt` Structure (MVP)
Each card stores a single patient’s most recent essential data as key–value pairs:

```txt
CARD_ID: UG-SC-2024-001234
NAME: Tumusiime Sarah
NIN: CF80012345678AB
DOB: 1985-03-15
GENDER: Female
BLOOD_GROUP: O+
PHONE: +256782123456
EMERGENCY_CONTACT: Mugisha John - +256701234567
ALLERGIES: Penicillin, Sulfa drugs
LAST_DIAGNOSIS: Malaria (P. falciparum) - 2024-12-10
LAST_VISIT: Mbarara RRH - Dr. Kiiza - 2024-12-10
CHRONIC_CONDITIONS: Hypertension (controlled)
LAST_UPDATE: 2024-12-16 14:30:00
FACILITY_CODE: MRRH-001
```

**MVP Behaviour**
- Desktop app parses this `.txt` into an internal Patient object.
- When the provider edits data, the app:
  - Updates the card `.txt` file.
  - Writes changes to local MySQL and, when online, to the central server.


### 4.2 MySQL Schema (Simplified)

**Tables (core for MVP):**

- `facilities`
  - `id` (PK)
  - `facility_code` (unique)
  - `name`
  - `district`

- `users`
  - `id` (PK)
  - `username` (unique)
  - `password_hash`
  - `role` (SYSTEM_ADMIN, HOSPITAL_ADMIN, PROVIDER)
  - `facility_id` (FK to facilities)

- `patients`
  - `id` (PK)
  - `card_id` (unique)
  - `nin` (unique)
  - `name`
  - `dob`
  - `gender`
  - `blood_group`
  - `phone`
  - `emergency_contact_name`
  - `emergency_contact_phone`

- `patient_clinical_summary`
  - `id` (PK)
  - `patient_id` (FK)
  - `allergies`
  - `chronic_conditions`
  - `last_diagnosis`
  - `last_visit_description` (e.g., "Mbarara RRH - Dr. Kiiza")
  - `last_visit_date`
  - `last_update`
  - `facility_code`

- `visits` (for future extension beyond summary)
  - `id` (PK)
  - `patient_id` (FK)
  - `facility_code`
  - `provider_id` (FK to users)
  - `diagnosis`
  - `visit_notes`
  - `visit_date`

- `appointments`
  - `id` (PK)
  - `patient_id`
  - `facility_code`
  - `provider_id`
  - `appointment_date`
  - `status` (SCHEDULED, COMPLETED, CANCELLED)

- `billing_records`
  - `id` (PK)
  - `patient_id`
  - `facility_code`
  - `amount`
  - `description`
  - `payment_status` (PENDING, PAID)
  - `created_at`

- `audit_logs`
  - `id` (PK)
  - `user_id`
  - `action` (e.g., READ_CARD, UPDATE_PATIENT, CREATE_APPOINTMENT)
  - `entity_type`
  - `entity_id`
  - `timestamp`


## 5. High-Level Architecture

- **Client Layer**: Java Swing desktop app running on Windows/Linux PCs in hospitals.
- **Smart Card Layer**: Represented by `.txt` files on a mounted drive or via an API wrapper.
- **Database Layer**: MySQL server (local or cloud hosted). For the FYP, you may:
  - Use a single MySQL instance that simulates the centralized cloud DB.
  - Optionally simulate offline mode with a local embedded DB (e.g., H2) and sync routines.


## 6. Core Workflows

### 6.1 Login

**Actors:** System Admin, Hospital Admin, Provider

1. User opens desktop app.
2. Login screen prompts for `username` and `password`.
3. Credentials verified against `users` table.
4. Role-based dashboard is shown.


### 6.2 Patient Registration (With Card Issuance)

**Actor:** Provider or Hospital Admin

1. Insert blank or unassigned SafeCard (simulated `.txt`) into reader.
2. Open **Patient Registration Screen**.
3. Enter required fields: NAME, NIN, DOB, GENDER, BLOOD_GROUP, PHONE, EMERGENCY_CONTACT, CHRONIC_CONDITIONS, ALLERGIES.
4. System generates `CARD_ID` and links to current `FACILITY_CODE`.
5. Save:
   - Write key–value pairs to card `.txt` in the defined format.
   - Create entries in `patients` and `patient_clinical_summary` in MySQL.


### 6.3 Card Read and Visit Update

**Actor:** Provider

1. Patient presents SafeCard at another registered facility.
2. Provider inserts card and opens **Card Read Screen**.
3. System parses `.txt`, fetches matching patient from MySQL via `CARD_ID` or `NIN`.
4. Provider opens **Clinical Summary Screen**:
   - Views allergies, chronic conditions, last diagnosis, last visit.
5. Provider conducts consultation and updates:
   - LAST_DIAGNOSIS, LAST_VISIT, CHRONIC_CONDITIONS, LAST_UPDATE, FACILITY_CODE.
6. On save:
   - Update `patient_clinical_summary` and create a new record in `visits`.
   - Rewrite `.txt` on the card with updated values.


### 6.4 Appointment Scheduling

**Actor:** Provider or Hospital Admin

1. From patient record, open **Appointments Screen**.
2. Choose provider, date/time, and facility location.
3. Save appointment to `appointments`.
4. Optionally write a short note or next appointment date into LAST_VISIT or notes field (for MVP clarity).


### 6.6 Sync Logic (Online vs Offline)

For MVP, assume the app is usually online. If you want extra credit:

- Maintain a local queue/table of `pending_updates` when network is down.
- When connection is restored, a **Sync Service** pushes updates to central MySQL.
- Conflicts can be resolved using `LAST_UPDATE` timestamps (latest wins for summary table).


## 7. Desktop Screens (Per Role)

### 7.1 Common Screen: Login
- Fields: Username, Password.
- Buttons: Login, Exit.
- On success, route to role-specific dashboard.


### 7.2 System Admin Screens

1. **System Admin Dashboard**
   - Summary tiles: Total facilities, total users, last 10 logins.
   - Navigation: Facilities, Users, Logs, Settings.

2. **Facility Management Screen**
   - Table of facilities with columns: FACILITY_CODE, Name, District, Status.
   - Actions: Add, Edit, Deactivate.

3. **User Management Screen**
   - Table of users (all facilities).
   - Fields: Username, Role, Facility, Active.
   - Actions: Add User, Reset Password, Deactivate.

4. **Audit Logs Screen**
   - Filter by user, facility, date range, action type.


### 7.3 Hospital Admin Screens

1. **Hospital Admin Dashboard**
   - Facility-specific stats: Today’s visits, appointments, active providers.

2. **Local User Management Screen**
   - Same as System Admin but filtered to own facility.

3. **Facility Activity Screen**
   - List of recent logins, recent patient updates, basic charts (optional).


### 7.4 Provider Screens

1. **Provider Dashboard**
   - Quick actions: Read Card, Search Patient, Today’s Appointments.

2. **Card Read / Patient Lookup Screen**
   - Button: "Read from Card" (select `.txt` file / read from reader).
   - Search field: NIN or CARD_ID.
   - On success: display short summary and open full Clinical Summary.

3. **Patient Registration/Edit Screen**
   - Fields mapping directly to `.txt` keys.
   - Buttons: Save, Write to Card, Cancel.

4. **Clinical Summary Screen**
   - Read-only basic info (NAME, NIN, DOB, GENDER, BLOOD_GROUP).
   - Editable: ALLERGIES, CHRONIC_CONDITIONS, LAST_DIAGNOSIS (text + date), LAST_VISIT (facility + clinician), FACILITY_CODE.
   - Buttons: Save & Write to Card, New Visit, View History.

5. **Visit History Screen (Basic)**
   - Table: Date, Facility, Provider, Diagnosis.

6. **Appointments Screen**
   - List and calendar view for the patient.
   - Buttons: Add Appointment, Edit, Mark Completed.


### 7.5 Patient View (Indirect)

- Providers can open a **Patient Summary View** and rotate the monitor or use a dedicated "Patient View" mode:
  - Big fonts, read-only.
  - Shows: Name, CARD_ID, key diagnoses, next appointment.


## 8. Technology Stack

- **Language:** Java (JDK 8+)
- **UI:** Java Swing
- **Database:** MySQL 5.7+ (local or remote)
- **ORM/DB Access:** JDBC (simple DAO pattern for MVP)
- **Smart Card Simulation:** File I/O for `.txt` cards; optional integration with smart card libraries later.


## 9. Security & Privacy (MVP Level)

- Password hashing for users (e.g., BCrypt or SHA-256 with salt for demonstration).
- Role-based access control enforced in UI and in service layer.
- Minimal PII exposure on shared screens.
- `.txt` on card is plain text for MVP demonstration purposes; clearly documented as a limitation.


## 10. Suggested Improvements for a Stronger MVP

1. **Encrypt Data on Card (Even for Demo)**
   - Instead of pure plain text, you can:
     - Base64-encode + simple AES encryption of the `.txt` contents.
     - Show that you understand confidentiality requirements, even if keys are stored simply.

2. **Implement Offline Queue and Sync**
   - Demonstrate Ugandan realistic conditions (unstable connectivity).
   - Use a local SQLite or H2 DB for offline caching and a sync button.

3. **Conflict Resolution Strategy**
   - Document a simple rule: latest `LAST_UPDATE` wins for summary.
   - Show this in your report as a design decision.

4. **Basic Reporting**
   - Add a small reporting screen for Hospital Admins: daily visits, top diagnoses.
   - Strengthens your case for health system utility.

5. **Audit Trail Visualization**
   - Show how logs can be filtered by patient or user, improving accountability.

6. **Configurable Card Fields**
   - Implement a configuration file or DB table that defines which fields are written to card.
   - Makes the design more extensible and professional.

7. **Basic Validation & UX Polish**
   - Input validation (NIN format, phone numbers, mandatory fields).
   - Clear error messages and confirmation dialogs.

8. **Architecture & Documentation**
   - Include in your final report:
     - Class diagrams (for Patient, CardService, SyncService, DAO classes).
     - Sequence diagrams for "Read Card & Update Visit" and "Register New Patient".
   - This will impress examiners by showing solid software engineering practice.


## 11. Success Criteria (For Evaluation)

- Correct login and role-based navigation.
- Successful registration of a new patient, creation of a `.txt` card file, and DB record.
- Ability to read card, load the patient, update LAST_DIAGNOSIS and LAST_VISIT, and re-write the card.
- Appointment creation and listing per patient.
- Basic billing entries attached to a patient.
- Visible audit logs showing who updated what and when.

This PRD defines a realistic, technically feasible MVP that demonstrates core EMR concepts, smart card integration (via `.txt`), and centralized multi-hospital support while remaining implementable for a final year Java + MySQL project.