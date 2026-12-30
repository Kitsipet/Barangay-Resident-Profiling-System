# 🏛️ Barangay Resident Profiling System

A console-based Community Management & Healthcare Record Information System built in **Java**. Designed for local government units (Barangays), this system manages resident demographics, household compositions, healthcare records, and public services using core **Object-Oriented Programming (OOP)** principles.

---

## 💡 Object-Oriented Design & Architecture

This project demonstrates clean OOP modeling and software design relationships:

| Relationship | Implementation Details |
| :--- | :--- |
| **Inheritance (`IS-A`)** | `BarangayOfficial` extends `Resident`, inheriting demographic attributes while adding administrative privileges and system credentials. |
| **Composition (`HAS-A`)** | `Household` owns a `List<Resident>`. A household manages the life cycle and assignment of its family members. |
| **Aggregation** | `Resident` references a `List<HealthRecord>`, and `BarangayOfficial` references assigned `List<Service>`. |
| **Encapsulation** | Strict accessor (getter) and mutator (setter) methods with defensive data parsing and fallback error handling (`NumberFormatException`). |

---

## 🌟 Key Features

### 🔐 1. Authentication & Role-Based Access
- **Official Sign-Up & Login:** Secure administrative credentials to protect resident records.
- **Session Tracking:** Tracks the currently logged-in official throughout all system modules.
- **Official Directory:** Lists registered barangay leaders, roles, and administrative profiles.

### 👤 2. Resident Management
- **Profiling:** Collects comprehensive demographics (ID, full name, gender, age, birthdate, occupation, contact details).
- **In-Place Updates:** Allows selective field updates without wiping existing demographic data.
- **Directory Search:** Instant lookups by unique Resident ID.

### 🏡 3. Household Management
- **Grouping:** Organizes residents under specific street addresses and designated household heads.
- **Dynamic Family Allocation:** Open a specific household to add or remove resident members.

### 🩺 4. Healthcare Record Tracking
- **Medical Consultation Logs:** Records visit dates, diagnoses/conditions, and prescribed treatments.
- **Resident Linkage:** Automatically retrieves and maps patient demographic information to their specific medical file.

### 📋 5. Barangay Public Services
- **Service Catalog:** Track community programs, application fees, statuses, and service descriptions.

---

## 📂 Project Structure

Ensure your project files are separated into individual `.java` files matching their class names:

```text
├── BarangayResidentProfilingSystem.java   # Main entry point & menu controller
├── BarangayOfficial.java                  # Administrative user class (subclass of Resident)
├── Resident.java                          # Base resident entity
├── Household.java                         # Household entity (manages resident list)
├── HealthRecord.java                      # Medical record entity
└── Service.java                           # Barangay service entity
```

---

## ⚙️ Tech Stack
- **Language:** Java (JDK 11 or higher recommended)
- **Collections Framework:** java.util.ArrayList, java.util.List
- **UI:** ANSI escape code styling (\u001B[...]) for colored terminal output.
- **Error Handling:** Safe numeric parsing using try-catch blocks for robust CLI input.
