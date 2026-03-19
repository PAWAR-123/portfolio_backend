# portfolio_backend
backend logic 
# 🚀 Full Stack Portfolio

## 📌 Project Overview

This project is a **Full Stack Web Application** designed to showcase my portfolio and handle user contact requests efficiently. It includes a responsive frontend and a robust backend built using modern Java technologies.

The application allows users to:

* View my portfolio details (skills, education, profile)
* Submit contact form messages
* Interact with a clean and responsive UI

---

## 🛠️ Tech Stack

### 💻 Frontend

* HTML5
* CSS3
* JavaScript
* jQuery
* Bootstrap (optional styling)

### ⚙️ Backend

* Java
* Spring Boot
* Spring MVC
* REST APIs

### 🗄️ Database

* MySQL

### 🧩 Architecture & Design Patterns

* Controller Layer
* Service Layer
* Repository Layer
* DTO (Data Transfer Object) Pattern
* MVC Architecture

---

## ✨ Features

* 📱 Fully Responsive Portfolio Website
* 🧾 Contact Form Integration
* 🔗 RESTful API for handling form submissions
* 🛡️ Layered Architecture (Controller → Service → Repository)
* 📦 Clean Code Structure with DTO usage
* ⚡ Real-time form handling

---

## 📂 Project Structure

```
project-root/
│
├── frontend/
│   ├── index.html
│   ├── style.css
│   ├── script.js
│
├── backend/
│   ├── controller/
│   ├── service/
│   ├── repository/
│   ├── dto/
│   ├── entity/
│
├── database/
│   ├── schema.sql
│
└── README.md
```

---

## 🔄 How It Works

1. User fills out the contact form on the frontend
2. Data is sent via HTTP request (POST API)
3. Spring Boot backend processes the request
4. Data is validated and transferred using DTO
5. Service layer handles business logic
6. Repository layer interacts with MySQL database
7. Response is sent back to frontend

---

## ▶️ Running the Project

### 🔹 Frontend

* Open `index.html` using Live Server (VS Code recommended)

### 🔹 Backend

1. Import project into IDE ( Eclipse)
2. Run Spring Boot application
3. Default server runs on:

```
http://localhost:8080
```

---

## 📬 API Endpoint

```
POST /api/contact
```

### Request Body (JSON)

```json
{
  "name": "Vikas",
  "email": "vikas@email.com",
  "project": "Portfolio",
  "message": "Hello!"
}
```

---


## 👨‍💻 Author

**Vikas Pawar**
Full Stack Java Developer

---

## ⭐ Conclusion

This project demonstrates my ability to build a **scalable full-stack application** using modern web technologies and clean architecture principles. It reflects my understanding of both frontend and backend development.

---


