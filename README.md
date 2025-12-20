StudyBuddy - Android Study Tracker By Steven Price
StudyBuddy is a mobile application built with Jetpack Compose and Firebase designed to help students track their focus time, manage subjects, and visualize their academic progress.

Full Demo Here: https://youtu.be/1Ze6XQ6SDo0

Core Features

<img width="325" height="738" alt="image" src="https://github.com/user-attachments/assets/1161bbaf-39fc-4bb8-8e30-36e88324bd32" />

1. Secure Authentication
Login Screen: Uses Firebase Email/Password Authentication to verify returning users and securely manage sessions.

<img width="324" height="739" alt="image" src="https://github.com/user-attachments/assets/587eb560-eac9-4146-a956-ed06f9e396bf" />

Sign Up Screen: Handles new user registration, instantly creating a unique User ID (UID) in the Firebase backend to isolate personal study data.

<img width="319" height="736" alt="image" src="https://github.com/user-attachments/assets/18a52f49-fa35-46d9-a9da-ceedcea2f247" />

2. Personalized Dashboard
The command center of the app, providing:

Subject Overview: A dynamic grid of enrolled classes.

Time Tracking: Real-time calculation of "Focused Time" synced from the local database.

Task Management: A glance at upcoming deadlines or study goals.

3. Academic Organization
Subjects List: Displays all subjects with an aggregated "Total Study Time" per subject.

Subject Details: A deep dive into a specific class, listing historical study sessions and performance statistics.

<img width="323" height="741" alt="image" src="https://github.com/user-attachments/assets/1c7b7c89-2131-4475-a31a-60eab7c85731" />

4. Study Session Logging
Users can "Add Study Session" to log:

Duration: The exact time spent studying.

Notes: Qualitative data on what was covered.

Rating: A self-assessment of how productive the session was.

Data Management (CRUD Operations)
The app utilizes Room Database for local persistence and Firebase for cloud identity, implementing the four fundamental "CRUD" operations:

Subjects
<img width="324" height="741" alt="image" src="https://github.com/user-attachments/assets/b96a3915-05a5-4c0a-9cff-5b2741dc55b5" />

Create: Add new classes (e.g., "Calculus", "Mobile Dev").

Read: Fetch and display the list of subjects on the Dashboard.

Update: Modify subject names or icons.

Delete: Remove a subject. Note: Implements Cascade Delete to ensure all associated study sessions are removed if a subject is deleted.

Study Sessions
Create: Log new focus blocks after a timer ends.

Read: Query sessions by specific subject, by date (for stats), or view an "all sessions" history.

Update/Delete: Correct or remove logged sessions to keep study data accurate.

Tech Stack
Language: Kotlin

UI Framework: Jetpack Compose

Backend: Firebase Auth

Local Database: Room SQLite

Navigation: Compose Navigation Component
