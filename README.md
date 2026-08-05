# Heart Imaging Records System

A JavaFX desktop application that simulates a heart imaging clinic's electronic records system. The application demonstrates role-based access control, patient record management, coronary artery calcium (CAC) scan management, and persistent storage using the local file system.

> **Disclaimer:** This project was developed for educational purposes to demonstrate object-oriented programming, JavaFX development, and software engineering principles. It is **not** intended for real medical use and does not implement the security or regulatory requirements (e.g., HIPAA) of a production healthcare system.

---

## Features

### User Authentication

The system supports multiple user roles with separate interfaces and permissions:

- Receptionist
- CT Scan Technician
- Heart Specialist

Each user logs into the application and is presented with functionality appropriate for their role.

### Patient Management

Receptionists can:

- Register new patients
- Store demographic information
- Record insurance information
- View existing patient records

### CT Scan Management

CT Scan Technicians can:

- Enter Coronary Artery Calcium (CAC) scan results
- Record individual artery calcium scores
- Save scan information for later review

### Physician Review

Heart Specialists can:

- Retrieve patient records
- Review CT scan results
- Examine patient history and imaging data

### Persistent Storage

Patient information and CT scan results are stored locally as text files, allowing the application to retain data between sessions without requiring a database server.

---

# Technologies Used

- Java 23
- JavaFX
- Gradle
- Object-Oriented Programming
- File I/O
- Java Collections Framework

---

# Software Engineering Concepts

This project demonstrates:

- Object-Oriented Design
- Inheritance
- Polymorphism
- Separation of UI and Business Logic
- Role-Based Access Control
- Data Persistence
- Exception Handling
- Modular Application Design

---

# Project Structure

```text
Heart-Imaging-Records-System/
│
├── build.gradle
├── settings.gradle
│
├── src/
│   ├── main/
│   │   └── java/
│   │       ├── Logic/
│   │       ├── UI/
│   │       └── Main.java
│
├── Patient_Records/
│
├── CT_Records/
│
└── README.md
```

---

# Requirements

- Java Development Kit (JDK) 23
- Gradle 8.10+ (or the Gradle Wrapper)

No manual JavaFX installation is required. Gradle automatically downloads the necessary JavaFX libraries during the build process.

---

# Building the Project

Clone the repository:

```bash
git clone https://github.com/clerma123/Heart-Imaging-Records-System.git
cd Heart-Imaging-Records-System
```

Build the project:

```bash
gradle build
```

or, if using the Gradle Wrapper:

```bash
./gradlew build
```

---

# Running the Application

Using Gradle:

```bash
gradle run
```

or with the Gradle Wrapper:

```bash
./gradlew run
```

The application will automatically download any required dependencies on the first run.

---

# Demo Login Credentials

The project includes demonstration accounts for each role.

| Role               | Username     | Password |
| ------------------ | ------------ | -------- |
| Receptionist       | Receptionist | 123      |
| CT Scan Technician | CT           | Tech     |
| Heart Specialist   | WheresThe    | doctor   |

These accounts exist solely to demonstrate the application's role-based functionality.

---

# Data Storage

Patient information is stored in:

```text
Patient_Records/
```

CT scan results are stored in:

```text
CT_Records/
```

The application automatically loads these records when appropriate.

---

# Future Improvements

Potential enhancements include:

- SQLite or PostgreSQL database support
- Password hashing and secure authentication
- Search and filtering capabilities
- Patient appointment scheduling
- Edit and delete functionality
- Improved user interface styling
- Unit and integration testing
- Audit logging
- Report generation
- HIPAA-compliant security practices

---

# Educational Goals

This project was designed to practice:

- Java application development
- JavaFX GUI programming
- Object-oriented software design
- File persistence
- Multi-user workflows
- Software architecture

---

# License

This project is provided for educational and portfolio purposes.
