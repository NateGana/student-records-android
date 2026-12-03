# Student Records

Group 9 - Student Records Android Application using Kotlin, Jetpack Compose, Room Database, Git and GitHub.

A CRUD app (Create, Read, Update, Delete) for student records: name, course and year level. Records are saved on the phone with Room, so they stay after the app is closed.

- Package: `com.example.studentrecords`
- Minimum SDK: API 24
- Language: Kotlin
- UI: Jetpack Compose
- Database: Room (SQLite)

## Team Members and Roles

| Member | Name | Role | Branch |
|---|---|---|---|
| 1 | GANA, NATHANIEL E. | Team Leader / Project Setup & Database | `feature/setup-docs` |
| 2 | ESCAREZ, KURT RONEL B. | CREATE: Add Student screen and validation | `feature/create` |
| 3 | GABI, CEDRIC GABRIELLE R. | READ: Student list and search | `feature/read` |
| 4 | MAURIN, KIM ALDRIN D. | UPDATE: Edit Student screen | `feature/update` |
| 5 | DEL ROSARIO, MIKAELA DENISSE J. | DELETE confirmation dialog and App Theme | `feature/delete` |

## How to Clone and Run

1. Install Git and Android Studio. Set up an emulator or a phone with USB debugging on.
2. In Android Studio, choose File > New > Project from Version Control, open the GitHub tab, select `student-records-android`, and click Clone. Click Trust Project.
3. Wait for Gradle sync to finish. The first sync can take several minutes.
4. Click the green Run button to start the app on your emulator or phone.

## Team Rules

1. Nobody pushes directly to `main`. All changes go through a pull request.
2. Every pull request needs at least one approval from the assigned reviewer.
3. Pull the latest `main` before starting work.
4. The project must build and run before opening a pull request.
5. Only the Team Leader changes Gradle files.

## Screenshot

Screenshot will be added once the app works.

## Sample Data

When the app is first installed, the database is created with 5 sample students (Juan Dela Cruz, Maria Santos, Pedro Reyes, Ana Garcia and Jose Rizal) so testers have records to search, edit and delete. If the database structure changes, uninstall the old app from the phone or emulator first.

## Gradle Setup

Room 2.8.5 and KSP 2.3.13 are added through the version catalog in `gradle/libs.versions.toml`. Only the Team Leader changes Gradle files.

## Team Motto

Team motto: TBD