# Faculty Salary Distribution System - Project Documentation

## Table of Contents
1. [Project Overview](#project-overview)
2. [Project Objectives](#project-objectives)
3. [System Architecture](#system-architecture)
4. [Technology Stack](#technology-stack)
5. [System Flow](#system-flow)
6. [Key Features](#key-features)
7. [Database Schema](#database-schema)
8. [Authentication & Authorization](#authentication--authorization)
9. [API Endpoints](#api-endpoints)
10. [User Workflows](#user-workflows)

---

## Project Overview

The **Faculty Salary Distribution System** is a comprehensive web-based application designed to streamline and automate the salary disbursement process for educational institutions. The system provides a secure, role-based platform where authorized personnel (Accounts department) can manage and disburse salaries to faculty members efficiently.

### Problem Statement
Traditional salary management systems often involve manual processes, lack proper audit trails, and don't provide real-time visibility into salary disbursements. This project aims to solve these challenges by providing a modern, automated solution.

---

## Project Objectives

### Primary Objectives
1. **Automate Salary Disbursement**: Streamline the process of disbursing salaries to faculty members
2. **Role-Based Access Control**: Ensure only authorized personnel (Accounts department) can manage salary operations
3. **Maintain Audit Trail**: Keep complete history of all salary transactions
4. **Provide Real-Time Visibility**: Allow faculty to view their salary history
5. **Ensure Security**: Implement JWT-based authentication with OAuth2 support

### Secondary Objectives
1. Support bulk salary disbursement for multiple faculty members
2. Provide detailed salary history with filtering capabilities
3. Enable editing and deletion of salary records (with proper authorization)
4. Implement automatic session management and logout
5. Prevent data loss through aggressive caching prevention

---

## System Architecture

### High-Level Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                     Client Layer (Browser)                   │
│  ┌────────────────────────────────────────────────────────┐ │
│  │         React Frontend (Port 3000)                     │ │
│  │  - Login Portal (Email/Password + Google OAuth)       │ │
│  │  - Dashboard (Employee List, Salary Management)       │ │
│  │  - Modals (Disburse, History, Edit, Delete)          │ │
│  └────────────────────────────────────────────────────────┘ │
└─────────────────────────────────────────────────────────────┘
                            ↕ HTTPS/REST API
┌─────────────────────────────────────────────────────────────┐
│                   Application Layer (Backend)                │
│  ┌────────────────────────────────────────────────────────┐ │
│  │      Spring Boot Application (Port 8081)               │ │
│  │  ┌──────────────────────────────────────────────────┐ │ │
│  │  │  Controllers (REST Endpoints)                    │ │ │
│  │  │  - AuthController, FacultyController             │ │ │
│  │  │  - OAuthController                               │ │ │
│  │  └──────────────────────────────────────────────────┘ │ │
│  │  ┌──────────────────────────────────────────────────┐ │ │
│  │  │  Security Layer                                  │ │ │
│  │  │  - JWT Token Provider                            │ │ │
│  │  │  - JWT Authentication Filter                     │ │ │
│  │  │  - Custom UserDetailsService                     │ │ │
│  │  └──────────────────────────────────────────────────┘ │ │
│  │  ┌──────────────────────────────────────────────────┐ │ │
│  │  │  Service Layer                                   │ │ │
│  │  │  - AuthService, EmployeeService                  │ │ │
│  │  │  - EmployeeSalaryService, TokenService           │ │ │
│  │  └──────────────────────────────────────────────────┘ │ │
│  │  ┌──────────────────────────────────────────────────┐ │ │
│  │  │  Repository Layer (JPA)                          │ │ │
│  │  │  - EmployeeRepository                            │ │ │
│  │  │  - EmployeeSalaryRepository                      │ │ │
│  │  │  - DepartmentRepository                          │ │ │
│  │  └──────────────────────────────────────────────────┘ │ │
│  └────────────────────────────────────────────────────────┘ │
└─────────────────────────────────────────────────────────────┘
                            ↕ JDBC
┌─────────────────────────────────────────────────────────────┐
│                    Data Layer (Database)                     │
│  ┌────────────────────────────────────────────────────────┐ │
│  │         MySQL Database (Port 3306)                     │ │
│  │  - departments (Department master data)               │ │
│  │  - employees (Faculty/Staff information)              │ │
│  │  - employee_salary (Salary transaction history)       │ │
│  └────────────────────────────────────────────────────────┘ │
└─────────────────────────────────────────────────────────────┘
```

---

## Technology Stack

### Frontend
- **Framework**: React 19.2.0
- **Routing**: React Router DOM 7.9.6
- **HTTP Client**: Fetch API (native)
- **Styling**: CSS3 (Dark theme with custom styling)
- **Build Tool**: React Scripts 5.0.1

### Backend
- **Framework**: Spring Boot 3.x
- **Language**: Java 17+
- **Security**: Spring Security with JWT
- **ORM**: Spring Data JPA / Hibernate
- **Database**: MySQL 8.x
- **Build Tool**: Maven

### Authentication
- **Primary**: JWT (JSON Web Tokens)
- **Secondary**: OAuth2 (Google Sign-In)
- **Password Hashing**: BCrypt

### Development Tools
- **Version Control**: Git
- **Database Management**: MySQL Workbench
- **API Testing**: Postman / curl
- **IDE**: IntelliJ IDEA / VS Code

---

## System Flow

### 1. User Authentication Flow

```
┌──────────┐
│  User    │
└────┬─────┘
     │
     ├─── Option 1: Email/Password Login
     │    │
     │    ├──> Enter credentials (email, password)
     │    │
     │    ├──> POST /api/auth/login
     │    │    {
     │    │      "email": "saurabhpandey576@gmail.com",
     │    │      "password": "password123"
     │    │    }
     │    │
     │    ├──> Backend validates credentials
     │    │    - Fetch employee from database
     │    │    - Verify BCrypt password hash
     │    │    - Check department (for role assignment)
     │    │
     │    ├──> Generate JWT Token
     │    │    - Include user ID, email, role, department
     │    │    - Set expiration (1 hour)
     │    │
     │    └──> Return LoginResponse
     │         {
     │           "accessToken": "eyJhbGc...",
     │           "employeeId": 11,
     │           "name": "Saurabh Pandey",
     │           "department": "Accounts"
     │         }
     │
     └─── Option 2: Google OAuth Login
          │
          ├──> Click "Sign in with Google"
          │
          ├──> Redirect to Google OAuth
          │    GET /api/oauth2/login
          │
          ├──> User authorizes on Google
          │
          ├──> Google redirects back with code
          │    GET /api/oauth2/callback?code=...
          │
          ├──> Backend exchanges code for tokens
          │    - Get access_token, id_token from Google
          │    - Fetch user info from Google
          │
          ├──> Create/Update employee record
          │    - Check if employee exists (by google_id)
          │    - Create new or update existing
          │
          ├──> Generate JWT Token
          │
          └──> Redirect to frontend with token in cookie
               - Set jwt_token cookie (HttpOnly=false)
               - Redirect to http://localhost:3000?oauth_success=true
```

### 2. Dashboard Data Loading Flow

```
┌──────────────┐
│  Dashboard   │
│  Component   │
└──────┬───────┘
       │
       ├──> useEffect() on mount
       │    │
       │    ├──> Check JWT token in localStorage
       │    │    - Parse token to get expiration
       │    │    - If expired: logout immediately
       │    │    - If valid: set auto-logout timer
       │    │
       │    └──> Call loadEmployees()
       │
       ├──> loadEmployees() function
       │    │
       │    ├──> GET /api/faculties?t={timestamp}
       │    │    Headers:
       │    │    - Authorization: Bearer {token}
       │    │    - Cache-Control: no-cache, no-store
       │    │
       │    ├──> Backend validates JWT
       │    │    - Extract token from header
       │    │    - Verify signature and expiration
       │    │    - Check role (must be ROLE_ACCOUNTS)
       │    │
       │    ├──> If unauthorized (401/403)
       │    │    - Frontend calls handleLogout()
       │    │    - Clear localStorage
       │    │    - Redirect to login
       │    │
       │    ├──> If authorized
       │    │    - Fetch all employees from database
       │    │    - Return as JSON array
       │    │
       │    └──> Frontend updates state
       │         - setEmployees(data)
       │         - Display in table/grid
       │
       └──> Display employee list
            - Show all employees in "History" tab
            - Filter professors in "Disburse" tab
```

### 3. Salary Disbursement Flow

```
┌─────────────────┐
│  Accounts User  │
└────────┬────────┘
         │
         ├──> Click "Disburse" button for a faculty
         │
         ├──> DisburseModal opens
         │    │
         │    ├──> Auto-populate fields
         │    │    - Fetch last salary from history
         │    │    - Pre-fill amount (if exists)
         │    │    - Generate description: "Salary for {Month} {Year}"
         │    │
         │    └──> User reviews/edits
         │         - Amount: e.g., 75000
         │         - Description: e.g., "Salary for November 2025"
         │
         ├──> Click "Disburse" button
         │    │
         │    ├──> POST /api/faculties/{id}/disburse
         │    │    {
         │    │      "amount": 75000,
         │    │      "description": "Salary for November 2025"
         │    │    }
         │    │
         │    ├──> Backend validates
         │    │    - Check JWT token (ROLE_ACCOUNTS required)
         │    │    - Validate amount > 0
         │    │    - Validate employee exists
         │    │
         │    ├──> Create salary record
         │    │    - Insert into employee_salary table
         │    │    - Set payment_date to current date
         │    │    - Link to employee_id
         │    │
         │    └──> Return success response
         │
         └──> Frontend updates
              - Show success message
              - Reload employee list
              - Close modal
```

### 4. Bulk Disbursement Flow

```
┌─────────────────┐
│  Accounts User  │
└────────┬────────┘
         │
         ├──> Switch to "Disburse Salary" tab
         │
         ├──> Select multiple faculty (checkboxes)
         │    - Only professors are shown
         │    - Can select all or individual
         │
         ├──> Click "Disburse to X Selected Faculty"
         │
         ├──> BulkDisburseModal opens
         │    │
         │    └──> User enters
         │         - Amount: e.g., 75000
         │         - Description: e.g., "November 2025 Salary"
         │
         ├──> Click "Disburse to All"
         │    │
         │    ├──> POST /api/faculties/bulk-disburse
         │    │    {
         │    │      "employeeIds": [3, 4, 5, 6, 7],
         │    │      "amount": 75000,
         │    │      "description": "November 2025 Salary"
         │    │    }
         │    │
         │    ├──> Backend processes
         │    │    - Validate JWT (ROLE_ACCOUNTS)
         │    │    - Loop through each employee ID
         │    │    - Create salary record for each
         │    │    - Use @Transactional for atomicity
         │    │
         │    └──> Return success response
         │         - Count of successful disbursements
         │
         └──> Frontend updates
              - Show success message: "Disbursed to 5 faculty"
              - Clear selections
              - Reload employee list
```

---

## Key Features

### 1. JWT Auto-Logout
**Purpose**: Automatically log out users when their session expires

**Implementation**:
- Parse JWT token on dashboard mount
- Extract expiration time (`exp` claim)
- Calculate time until expiry
- Set JavaScript timer to trigger logout
- Show alert: "Session expired. You have been logged out."

**Code Location**: `Dashboard.jsx` - `useEffect()` hook

### 2. Auto-Populate Disbursement
**Purpose**: Pre-fill salary amount and description to save time

**Implementation**:
- When DisburseModal opens, fetch employee's salary history
- Get the most recent salary record
- Pre-fill "Amount" field with last paid amount
- Auto-generate "Description" as "Salary for {Current Month} {Year}"

**Code Location**: `DisburseModal.jsx` - `useEffect()` hook

### 3. Role-Based Access Control
**Purpose**: Ensure only Accounts department can manage salaries

**Implementation**:
- JWT token includes `roles` claim (e.g., "ROLE_ACCOUNTS")
- Backend endpoints protected with `@PreAuthorize("hasRole('ACCOUNTS')")`
- Frontend checks role to show/hide features
- Unauthorized requests return 403 Forbidden

**Code Location**: 
- Backend: `SecurityConfig.java`, `JwtTokenProvider.java`
- Frontend: `Dashboard.jsx`

### 4. Salary History Tracking
**Purpose**: Maintain complete audit trail of all salary transactions

**Implementation**:
- Every disbursement creates a record in `employee_salary` table
- Records include: amount, description, payment_date, employee_id
- History modal shows all records for a specific employee
- Supports editing and deletion (with authorization)

**Code Location**: `SalaryHistoryModal.jsx`, `EmployeeSalaryService.java`

### 5. OAuth2 Integration
**Purpose**: Allow users to sign in with Google accounts

**Implementation**:
- Google OAuth 2.0 authorization code flow
- Exchange code for access_token and id_token
- Fetch user info from Google
- Create/update employee record with google_id
- Generate JWT token for session management

**Code Location**: `OAuthController.java`, `TokenService.java`

---

## Database Schema

### Tables

#### 1. departments
```sql
CREATE TABLE departments (
    department_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL UNIQUE,
    capacity INT
);
```

**Purpose**: Store department master data  
**Sample Data**: Accounts, Computer Science and Engineering, Electronics and Communication

#### 2. employees
```sql
CREATE TABLE employees (
    employee_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255),
    title VARCHAR(100),
    photograph_path VARCHAR(255),
    google_id VARCHAR(255) UNIQUE,
    department_id BIGINT,
    FOREIGN KEY (department_id) REFERENCES departments(department_id)
);
```

**Purpose**: Store employee/faculty information  
**Key Fields**:
- `email`: Used for login
- `password`: BCrypt hashed password
- `google_id`: For OAuth users
- `department_id`: Links to department (determines role)

#### 3. employee_salary
```sql
CREATE TABLE employee_salary (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    employee_id BIGINT NOT NULL,
    payment_date DATE NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    description VARCHAR(255),
    FOREIGN KEY (employee_id) REFERENCES employees(employee_id)
);
```

**Purpose**: Store salary transaction history  
**Key Fields**:
- `employee_id`: Links to employee
- `payment_date`: When salary was disbursed
- `amount`: Salary amount
- `description`: Transaction description

### Entity Relationships

```
departments (1) ──────< (N) employees
                             │
                             │ (1)
                             │
                             ▼
                           (N) employee_salary
```

---

## Authentication & Authorization

### JWT Token Structure

**Header**:
```json
{
  "alg": "HS256",
  "typ": "JWT"
}
```

**Payload**:
```json
{
  "sub": "saurabhpandey576@gmail.com",
  "employeeId": 11,
  "roles": "ROLE_ACCOUNTS",
  "department": "Accounts",
  "iat": 1732704000,
  "exp": 1732707600
}
```

**Signature**: HMACSHA256(base64UrlEncode(header) + "." + base64UrlEncode(payload), secret)

### Role Assignment Logic

```java
// In AuthService.java
String departmentName = employee.getDepartment().getName();
// "Accounts" → "ROLE_ACCOUNTS"
// "Computer Science and Engineering" → "ROLE_COMPUTER_SCIENCE_AND_ENGINEERING"
String role = "ROLE_" + departmentName.toUpperCase().replace(" ", "_");
```

### Authorization Rules

| Endpoint | Required Role | Description |
|----------|--------------|-------------|
| `/api/auth/login` | None (Public) | User login |
| `/api/oauth2/**` | None (Public) | OAuth flow |
| `/api/faculties` | ROLE_ACCOUNTS | Get all employees |
| `/api/faculties/{id}` | ROLE_ACCOUNTS | Get employee by ID |
| `/api/faculties/{id}/disburse` | ROLE_ACCOUNTS | Disburse salary |
| `/api/faculties/bulk-disburse` | ROLE_ACCOUNTS | Bulk disburse |
| `/api/faculties/{id}/salary-history` | Any authenticated | View salary history |

---

## API Endpoints

### Authentication Endpoints

#### POST /api/auth/login
**Purpose**: Authenticate user with email/password

**Request**:
```json
{
  "email": "saurabhpandey576@gmail.com",
  "password": "password123"
}
```

**Response**:
```json
{
  "accessToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "employeeId": 11,
  "name": "Saurabh Pandey",
  "department": "Accounts"
}
```

### Faculty Management Endpoints

#### GET /api/faculties
**Purpose**: Get all employees  
**Authorization**: ROLE_ACCOUNTS required  
**Response**: Array of employee objects

#### GET /api/faculties/{id}
**Purpose**: Get employee by ID  
**Authorization**: ROLE_ACCOUNTS required  
**Response**: Single employee object

#### POST /api/faculties/{id}/disburse
**Purpose**: Disburse salary to a faculty member

**Request**:
```json
{
  "amount": 75000.00,
  "description": "Salary for November 2025"
}
```

**Response**:
```json
{
  "id": 123,
  "employeeId": 3,
  "paymentDate": "2025-11-27",
  "amount": 75000.00,
  "description": "Salary for November 2025"
}
```

#### POST /api/faculties/bulk-disburse
**Purpose**: Disburse salary to multiple faculty members

**Request**:
```json
{
  "employeeIds": [3, 4, 5, 6],
  "amount": 75000.00,
  "description": "November 2025 Salary"
}
```

**Response**:
```json
{
  "message": "Disbursed to 4 faculty members successfully"
}
```

### Salary History Endpoints

#### GET /api/faculties/{id}/salary-history
**Purpose**: Get salary history for an employee  
**Authorization**: Any authenticated user  
**Response**: Array of salary records

#### PUT /api/faculties/salary/{salaryId}
**Purpose**: Update a salary record

**Request**:
```json
{
  "amount": 80000.00,
  "description": "Updated: November 2025 Salary"
}
```

#### DELETE /api/faculties/salary/{salaryId}
**Purpose**: Delete a salary record  
**Authorization**: ROLE_ACCOUNTS required

---

## User Workflows

### Workflow 1: Accounts User - Disburse Salary

1. **Login**
   - Navigate to http://localhost:3000
   - Enter email: `saurabhpandey576@gmail.com`
   - Enter password: `password123`
   - Click "Login"

2. **View Employees**
   - Dashboard loads with all employees
   - See two tabs: "History" and "Disburse Salary"

3. **Disburse to Individual**
   - Switch to "Disburse Salary" tab
   - See list of professors only
   - Click "Disburse" button for a faculty
   - Modal opens with pre-filled amount and description
   - Review/edit details
   - Click "Disburse"
   - Success message appears
   - Employee list refreshes

4. **Bulk Disburse**
   - Select multiple faculty using checkboxes
   - Click "Disburse to X Selected Faculty"
   - Enter amount and description
   - Click "Disburse to All"
   - Success message shows count
   - Selections clear

### Workflow 2: Faculty User - View Salary History

1. **Login**
   - Login with faculty credentials
   - Dashboard loads

2. **View Own History**
   - Click "History" button for own record
   - Modal shows all salary records
   - See payment dates, amounts, descriptions

3. **Auto-Logout**
   - After 1 hour of inactivity
   - Alert appears: "Session expired"
   - Redirected to login page

---

## Security Features

### 1. Password Security
- BCrypt hashing with salt (strength: 10)
- Passwords never stored in plain text
- Password validation on login

### 2. JWT Security
- Signed with HMAC-SHA256
- Secret key stored in application.properties
- Expiration time: 1 hour
- Token validated on every request

### 3. CORS Protection
- Configured to allow only localhost:3000, localhost:3001
- Credentials allowed for cookie-based auth
- Prevents cross-origin attacks

### 4. SQL Injection Prevention
- JPA/Hibernate parameterized queries
- No raw SQL string concatenation
- Input validation on all endpoints

### 5. Session Management
- Automatic logout on token expiration
- Manual logout clears all session data
- OAuth sessions managed separately

---

## Deployment Instructions

### Prerequisites
- Java 17 or higher
- Node.js 16 or higher
- MySQL 8.0 or higher
- Maven 3.6 or higher

### Backend Setup

1. **Configure Database**
   ```properties
   # application.properties
   spring.datasource.url=jdbc:mysql://localhost:3306/academic_salary_distribution
   spring.datasource.username=root
   spring.datasource.password=your_password
   ```

2. **Run Database Scripts**
   ```bash
   mysql -u root -p < src/main/resources/sql/insert_data.sql
   ```

3. **Start Backend**
   ```bash
   cd FacultySalaryDistribution
   mvn spring-boot:run
   ```
   Backend runs on: http://localhost:8081

### Frontend Setup

1. **Install Dependencies**
   ```bash
   cd FrontEnd/salary-frontend
   npm install
   ```

2. **Start Frontend**
   ```bash
   npm start
   ```
   Frontend runs on: http://localhost:3000

### Access the Application
- URL: http://localhost:3000
- Test Credentials:
  - Email: `saurabhpandey576@gmail.com`
  - Password: `password123`

---

## Conclusion

The Faculty Salary Distribution System successfully addresses the challenges of manual salary management by providing:

✅ **Automated Processes**: Streamlined salary disbursement with bulk operations  
✅ **Security**: JWT-based authentication with role-based access control  
✅ **Audit Trail**: Complete history of all salary transactions  
✅ **User Experience**: Auto-populate features and intuitive interface  
✅ **Scalability**: Modern architecture supporting future enhancements  

The system is production-ready and can be deployed in educational institutions to improve efficiency and transparency in salary management operations.

---

**Document Version**: 1.0  
**Last Updated**: November 27, 2025  
**Author**: Saurabh Pandey
