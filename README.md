# 📝 Blog Management System - Java Console Application

Welcome to the **Blog Management System**, a console-based Java application built with basic **file handling**, **object-oriented programming**, and **user role management** features.

This was developed as part of my Java learning journey to strengthen my understanding of:
- Java fundamentals
- File I/O operations
- OOP concepts (Classes, Objects, Encapsulation)
- Project structuring
- Console-based interactions

---

## 🚀 Features

### 👤 User Panel
- ✍️ **Sign Up / Sign In**
- 📝 **Create a Blog Post**
- 📖 **Read All Blog Posts**
- 🔍 **View a Specific Post**
- ❌ **Delete Own Blog Post**

### 🔐 Admin Panel
- 👥 **View All Users**
- 🗑️ **Delete Any User**
- 📃 **View All Blog Posts**
- 🗑️ **Delete Any Blog Post**

---

## 📁 Project Structure

📦 BlogManagementSystem
├── 📄 Main.java                  # Entry point of the application
├── 📁 model
│   └── 📄 blogPost.java          # Blog post data model
├── 📁 storage
│   └── 📄 blogServices.java      # Handles file storage/retrieval of blog data
├── 📁 service
│   └── 📄 blogService.java       # Business logic for blog post operations
├── 📁 userManagement
│   └── 📄 user.java              # User model (uid, password, role)
├── 📁 userServices
│   └── 📄 userService.java       # Manages user registration, login, and storage
├── 📁 util
│   └── 📄 inputhelper.java       # Helper for reading user input
---

- **`Main.java`**: Entry point for the application
- **`userService`**: Handles user authentication and data management
- **`blogService`**: Core logic for blog CRUD operations
- **`blogServices`**: Handles storage and retrieval of blog data
- **`inputhelper`**: Utility for user input

---

## 🛠️ Tech Stack

- **Java (JDK 17+)**
- **File I/O (No database used)**
- **OOP Principles**
- **Console-Based UI**

---

## 🔓 Admin Credentials (Sample)

> You can create an admin using the signup form and assign `admin` as the role, or manually add an admin to the file.

---

## 🧠 What I Learned

- Structuring Java projects using packages
- Implementing CRUD with file storage
- Handling user input effectively
- Creating role-based access
- Building console menus and navigation

---

## Developed by Prasoon Mishra
