# Campus Course & Records Manager (CCRM)

## Project Overview

[cite_start]CCRM is a console-based Java application for managing students, courses, enrollments, and records at an educational institute[cite: 4]. [cite_start]It is built using Java SE and demonstrates core Java principles including Object-Oriented Programming, modern I/O with NIO.2, the Stream API, and various language features[cite: 11, 12].

---

## How to Run the Project

1.  **Prerequisites**:
    * Java Development Kit (JDK) 17 or higher.
    * An IDE like Eclipse or IntelliJ IDEA, or build from the command line.

2.  **Running from IDE**:
    * Import the project into your IDE.
    * Locate the `MainMenu.java` file in the `edu.ccrm.cli` package.
    * Right-click and select "Run as Java Application".

3.  [cite_start]**Enabling Assertions**[cite: 137]:
    * [cite_start]Assertions are used to check for internal invariants (e.g., course credit values)[cite: 89].
    * To enable them, go to your Run Configuration in the IDE, find the "VM options" or "VM arguments" field, and add `-ea`.

---

## Required Java Knowledge Explanations

### [cite_start]Evolution of Java (Short Timeline) [cite: 42, 132]

* **1995**: Java 1.0 released by Sun Microsystems.
* **1998**: Java 2 (J2SE 1.2) released, introducing Swing, Collections, etc.
* **2004**: Java 5 (J2SE 5.0) released, adding Generics, Enums, Annotations.
* **2014**: Java 8 released, a major update with Lambdas, Streams, and a new Date/Time API.
* **2018**: Oracle shifts to a 6-month release cycle starting with Java 11 (LTS).
* **2021**: Java 17 (LTS) released, providing further performance and language improvements.

### [cite_start]Java ME vs SE vs EE [cite: 43, 133]

| Feature           | Java ME (Micro Edition)                          | Java SE (Standard Edition)                            | Java EE (Enterprise Edition)                             |
| ----------------- | ------------------------------------------------ | ----------------------------------------------------- | -------------------------------------------------------- |
| **Target** | Resource-constrained devices (e.g., old mobiles) | Desktop, servers, general-purpose applications        | Large-scale, distributed, web, and network applications  |
| **Core API** | A subset of the Java SE API                      | The core Java platform (JVM, lang, util, io, etc.)    | Built on top of Java SE                                  |
| **Key Features** | Small footprint, specific profiles (MIDP)        | Swing, AWT, Collections, Streams, NIO.2               | Servlets, JSP, EJB, JPA, RESTful web services            |
| **This Project** | Not Used                                         | **This project is built using Java SE** | Not Used                                                 |

### [cite_start]Java Architecture: JDK, JRE, JVM [cite: 44, 134]

* **JVM (Java Virtual Machine)**: An abstract machine that provides a runtime environment to execute Java bytecode. It's platform-dependent and interprets the compiled `.class` files.
* **JRE (Java Runtime Environment)**: The software package that contains what is required to run a Java program. It includes the JVM, core classes, and supporting files. You need the JRE to *run* Java applications.
* **JDK (Java Development Kit)**: A superset of the JRE. It contains everything in the JRE, plus development tools like the compiler (`javac`), debugger (`jdb`), and archiver (`jar`). You need the JDK to *develop* Java applications.


### [cite_start]Errors vs. Exceptions in Java [cite: 83]

* **Error**: Represents serious problems that a reasonable application should not try to catch, like `OutOfMemoryError` or `StackOverflowError`. They usually indicate unrecoverable conditions.
* **Exception**: Represents conditions that a reasonable application might want to catch. There are two types:
    * **Checked Exceptions**: Must be declared in a method's `throws` clause or handled in a `try-catch` block (e.g., `IOException`, our custom `DuplicateEnrollmentException`).
    * **Unchecked (Runtime) Exceptions**: Do not need to be explicitly handled. They often indicate programming errors, like `NullPointerException` or `ArrayIndexOutOfBoundsException`.

---

## Installation and Setup Screenshots

### [cite_start]1. JDK Installation Verification [cite: 139]

(Place your screenshot of the `java -version` command output here)

### [cite_start]2. Eclipse Project Setup [cite: 46, 140]

(Place your screenshot of the CCRM project structure in the Eclipse Package Explorer here)

### [cite_start]3. Program Running in Console [cite: 141]

(Place your screenshot showing the main menu and a sample operation like listing students)

### [cite_start]4. Exports/Backups Folder Structure [cite: 142]

(Place your screenshot of the file explorer showing the `ccrm_data` directory with the `exports` and `backups` sub-folders, including a timestamped backup)

---

## [cite_start]Mapping of Syllabus Topics to Code [cite: 136]

| Syllabus Topic                     | File(s) / Method(s) Where Demonstrated                                  |
| ---------------------------------- | ----------------------------------------------------------------------- |
| **OOP Pillars** | `Person.java`, `Student.java` (Inheritance, Abstraction, Polymorphism)    |
| **Encapsulation** | All domain classes use private fields with public getters/setters.        |
| **Singleton Pattern** | `AppConfig.java`                                                        |
| **Builder Pattern** | `Course.java` (with its static nested `CourseBuilder` class)             |
| **NIO.2 File I/O** | `FileService.java` (uses `Path`, `Files`, `walk`, `copy`)               |
| **Streams API (File I/O)** | `FileService.java` (`Files.lines()`, `Files.walk()`)                      |
| **Streams API (Data Processing)** | `MainMenu.java` (`runReports`), `EnrollmentService.java`                |
| **Lambdas** | `MainMenu.java` (in `runReports` for sorting), `EnrollmentService.java`   |
| **Custom Exceptions** | `DuplicateEnrollmentException.java`, `MaxCreditLimitExceededException.java` |
| **Recursion** | `DirectorySizeCalculator.java` (`calculateSize` method)                 |
| **Date/Time API** | `Student.java` (registrationDate), `Enrollment.java` (enrollmentDate)     |
| **Enums with Constructors** | `Grade.java`, `Semester.java`                                           |
| **Loops & Switch** | `MainMenu.java` (`run` method uses `while` and `switch`)                |