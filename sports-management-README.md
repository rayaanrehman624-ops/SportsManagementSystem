# 🏆 Sports Management System

A desktop application built with **JavaFX** to manage university/college sports events — add games, manage faculty, register students, and track everything through role-based dashboards.

![Java](https://img.shields.io/badge/Java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![JavaFX](https://img.shields.io/badge/JavaFX-%235372A4.svg?style=for-the-badge&logo=java&logoColor=white)
![Storage](https://img.shields.io/badge/Storage-File%20Based-orange?style=for-the-badge)

---

## ✨ Features

### 🔐 Login System
- Login page as the entry point of the application
- Role-based dashboards after login

### 🎮 Game Management
- Manage **3 sports:** Football ⚽, Cricket 🏏, Basketball 🏀
- Game dashboard to view all available games
- Add new sports events

### 📅 Event Management
- **Add Event Page** — create new sports events
- Track event details in one place

### 👨‍🏫 Faculty Management
- **Add Faculty Page** — register faculty members
- Assign and manage faculty for sports activities

### 🎓 Student Dashboard
- Students can view games and events
- Register for sports through the student interface

### 📁 Data Persistence
- All records saved using a custom **FileStorage** utility — no database needed

---

## 🛠️ Tech Stack

- **Language:** Java
- **GUI Framework:** JavaFX
- **Styling:** CSS (`style.css`)
- **Data Storage:** File-based (via `FileStorage` class)

---

## 📁 Project Structure

```
SportsManagementSystem/
├── Main.java              # Application entry point (launches LoginPage)
├── LoginPage.java         # Login screen
├── Dashboard.java         # Main dashboard
├── StudentDashboard.java  # Student view
├── GameDashboard.java     # Games overview
├── GameManager.java       # Manages Football, Cricket, Basketball
├── Student.java           # Student data model
├── AddEventPage.java      # Add new sports events
├── AddFacultyPage.java    # Add faculty members
├── FileStorage.java       # File read/write utility
└── style.css              # Application styling
```

---

## 🚀 How to Run

### Prerequisites
- JDK 17 or later
- JavaFX SDK ([download](https://gluonhq.com/products/javafx/))

### Option 1 — IDE (IntelliJ IDEA / NetBeans / Eclipse)
1. Open the project in your IDE
2. Add the JavaFX SDK to your project libraries
3. Set `Main.java` as the main class
4. Add VM options (see below) and run

**VM options:**
```
--module-path "C:\path\to\javafx-sdk-XX\lib" --add-modules javafx.controls,javafx.fxml
```

### Option 2 — Terminal

**Windows:**
```bash
javac --module-path "C:\path\to\javafx-sdk\lib" --add-modules javafx.controls *.java
java --module-path "C:\path\to\javafx-sdk\lib" --add-modules javafx.controls Main
```

> ⚠️ **Note:** If your JavaFX SDK version differs, adjust the paths and module list accordingly.

---

## 🔑 Default Login Credentials

<!-- TODO: Fill in your actual login credentials -->

| Role | Username | Password |
|------|----------|----------|
| Admin | `admin` | `admin` |
| Student | — | — |

---

## 🗄️ Data Storage

This project uses **simple file-based storage** — all records (games, events, faculty, students) are saved to files via the `FileStorage` class. No database required — perfect for learning, and easy to upgrade later.

---

## 📸 Screenshots

<!-- Add screenshots of your app here -->
<!-- ![Login Page](screenshots/login.png) -->
<!-- ![Dashboard](screenshots/dashboard.png) -->

---

## 🔮 Future Improvements

- [ ] Replace file storage with **MySQL / SQLite** database
- [ ] Student registration with validation
- [ ] Match scheduling & results tracking
- [ ] Team formation and player stats
- [ ] Notifications for upcoming events
- [ ] Dark mode 🌙

---

## 👨‍💻 Author

**Rayaan-ur Rehman**
- GitHub: [@rayaanrehman624-ops](https://github.com/rayaanrehman624-ops)
- Email: [rayaanrehman624@gmail.com](mailto:rayaanrehman624@gmail.com)

---

⭐ If you like this project, give it a star!
