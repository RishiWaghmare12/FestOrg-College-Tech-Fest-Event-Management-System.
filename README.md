# 🎪 FestOrg — College Festival Management Platform

<div align="center">

![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5-brightgreen?style=for-the-badge&logo=spring)
![React](https://img.shields.io/badge/React-18-blue?style=for-the-badge&logo=react)
![TypeScript](https://img.shields.io/badge/TypeScript-5.x-3178C6?style=for-the-badge&logo=typescript)
![Docker](https://img.shields.io/badge/Docker-Ready-2496ED?style=for-the-badge&logo=docker)
![AWS](https://img.shields.io/badge/AWS-Secrets%20Manager-FF9900?style=for-the-badge&logo=amazonaws)
![MySQL](https://img.shields.io/badge/MySQL-Database-4479A1?style=for-the-badge&logo=mysql)

**A full-stack web application for managing college festivals, programs, and bookings — with payment integration, email notifications, and role-based access.**

[Features](#-features) • [Tech Stack](#-tech-stack) • [Local Setup](#-local-setup) • [Docker Setup](#-docker-setup) • [AWS Secrets Manager](#-aws-secrets-manager-setup) • [API Reference](#-api-reference)

</div>

---

## ✨ Features

### 🎓 For Students
- Browse and discover upcoming college festivals
- Register and book programs (solo or group)
- Pay securely via Razorpay
- Receive email confirmation after booking

### 🏫 For Colleges
- Create and manage festivals and programs
- Set pricing, capacity, and program types
- Track bookings and export data to Excel

### 👨‍💼 For Admins
- Approve or reject festival requests
- Manage users, colleges, and platform-wide data
- Full oversight dashboard

---

## 🛠 Tech Stack

### Backend
| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 17 | Runtime |
| Spring Boot | 3.5 | Framework |
| Spring Security | — | Authentication & Authorization |
| Spring Data JPA | — | ORM / Database layer |
| MySQL | — | Relational database |
| Razorpay Java SDK | 1.4.4 | Payment processing |
| Apache POI | 5.2.3 | Excel export |
| AWS SDK (Secrets Manager) | 2.20.0 | Secure credential storage |
| Lombok | — | Boilerplate reduction |

### Frontend
| Technology | Version | Purpose |
|------------|---------|---------|
| React | 18.3 | UI Framework |
| TypeScript | 5.5 | Type safety |
| Vite | 5.4 | Build tool / Dev server |
| Tailwind CSS | 3.4 | Styling |
| React Router DOM | 7.x | Client-side routing |
| Lucide React | 0.344 | Icon library |

### DevOps / Infrastructure
| Technology | Purpose |
|------------|---------|
| Docker | Containerization |
| Docker Compose | Multi-container orchestration |
| Nginx | Frontend static file serving |
| AWS Secrets Manager | Secure storage for DB, mail, and payment credentials |

---

## 📁 Project Structure

```
FestOrg-College-Tech-Fest-Event-Management-System/
├── backend/                        # Spring Boot application
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   ├── com/FestOrg/FestOrg/
│   │   │   │   │   ├── config/     # Security, DB, Mail, Razorpay, CORS config
│   │   │   │   │   ├── Controller/ # REST controllers
│   │   │   │   │   ├── model/      # JPA entity classes
│   │   │   │   │   ├── repository/ # Spring Data repositories
│   │   │   │   │   └── service/    # Business logic
│   │   │   │   └── dto/            # Data Transfer Objects
│   │   │   └── resources/
│   │   │       ├── application.properties
│   │   │       └── data.sql        # Seed data
│   │   └── test/
│   ├── Dockerfile
│   └── pom.xml
│
├── frontend/                       # React + TypeScript application
│   ├── src/
│   │   ├── components/             # Reusable UI components
│   │   ├── pages/                  # Route-level page components
│   │   ├── context/                # React context providers
│   │   └── utils/                  # Helper utilities
│   ├── nginx.conf                  # Nginx config for production
│   ├── Dockerfile
│   ├── vite.config.ts
│   └── package.json
│
├── docker-compose.yml              # Docker Compose configuration
├── .env.example                    # Environment variable template
├── .gitignore
├── LICENSE
└── README.md
```

---

## 🔐 AWS Secrets Manager Setup

This application pulls all sensitive credentials from AWS Secrets Manager at runtime — no secrets are stored in config files.

### Required Secrets

| Secret Name | Keys Required |
|-------------|--------------|
| `prod/festorg/db` | `username`, `password`, `host`, `port`, `dbname` |
| `prod/festorg/razorpay` | `key`, `secret` |
| `prod/festorg/mail` | `username`, `password` |

### Required IAM Policy

Attach this policy to the IAM user or role used by the application:

```json
{
  "Version": "2012-10-17",
  "Statement": [
    {
      "Effect": "Allow",
      "Action": "secretsmanager:GetSecretValue",
      "Resource": "arn:aws:secretsmanager:us-east-1:*:secret:prod/festorg/*"
    }
  ]
}
```

---

## � Local Setup (Without Docker)

Use this approach when you want to run the app locally for development.

### Prerequisites
- Java 17+
- Node.js 18+ and npm
- MySQL 8+
- Maven (or use the included `mvnw` wrapper)
- AWS credentials configured (via `~/.aws/credentials` or environment variables)

### 1. Clone the repository

```bash
git clone https://github.com/RishiWaghmare12/FestOrg-College-Tech-Fest-Event-Management-System..git
cd FestOrg-College-Tech-Fest-Event-Management-System.
```

### 2. Set up the database

Create a MySQL database (the name should match what you put in AWS Secrets Manager under `prod/festorg/db`):

```sql
CREATE DATABASE festorg;
```

### 3. Configure AWS credentials

Make sure your environment has AWS credentials that can read from Secrets Manager:

```bash
export AWS_ACCESS_KEY_ID=your_access_key
export AWS_SECRET_ACCESS_KEY=your_secret_access_key
export AWS_REGION=us-east-1
```

Or configure them via `~/.aws/credentials`.

### 4. Run the backend

```bash
cd backend
./mvnw spring-boot:run
```

The backend starts on **http://localhost:3048**

### 5. Run the frontend

```bash
cd frontend
npm install
npm run dev
```

The frontend starts on **http://localhost:5173**

---

## 🐳 Docker Setup

Use this approach to run the full stack with a single command.

### Prerequisites
- Docker Desktop (or Docker Engine + Docker Compose)
- AWS credentials for Secrets Manager

### 1. Clone the repository

```bash
git clone https://github.com/RishiWaghmare12/FestOrg-College-Tech-Fest-Event-Management-System..git
cd FestOrg-College-Tech-Fest-Event-Management-System.
```

### 2. Create the environment file

```bash
cp .env.example .env
```

Edit `.env` and fill in your AWS credentials:

```env
AWS_ACCESS_KEY_ID=your_access_key_here
AWS_SECRET_ACCESS_KEY=your_secret_access_key_here
AWS_REGION=us-east-1
```

### 3. Build and start

```bash
docker compose up --build
```

To run in the background:

```bash
docker compose up --build -d
```

### 4. Stop the application

```bash
docker compose down
```

---

## 🌐 Accessing the Application

| Service | URL |
|---------|-----|
| Frontend | http://localhost:3005 |
| Backend API | http://localhost:3048 |
| Dev frontend (local) | http://localhost:5173 |

---

## 📦 Pull Pre-built Images from Docker Hub

If you want to skip the build step, pull the pre-built images:

```bash
docker pull rishiwaghmare12/festorg-college-tech-fest-backend:v1.0
docker pull rishiwaghmare12/festorg-college-tech-fest-frontend:v1.0
```

Then run with Docker Compose as shown above.

---

## 📡 API Reference

### Auth

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/login` | Login and receive token |
| POST | `/api/auth/forgot-password` | Request password reset email |
| POST | `/api/auth/reset-password` | Reset password with token |

### Students

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/students/register` | Register a new student |
| GET | `/api/students/{id}` | Get student profile |

### Festivals (Public)

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/public/fests` | List all approved festivals |
| GET | `/api/fests/{id}` | Get festival details |
| GET | `/api/fests/{id}/programs` | Get programs under a festival |

### Bookings

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/bookings/create-order` | Create a Razorpay payment order |
| POST | `/api/bookings/confirm` | Confirm booking after payment |

### College

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/college/register` | Register a college |
| GET | `/api/college/fests` | Get fests for logged-in college |

### Admin

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/admin/fests` | List all pending/approved fests |
| POST | `/api/admin/fests/{id}/approve` | Approve a festival |
| POST | `/api/admin/fests/{id}/reject` | Reject a festival |

---

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch: `git checkout -b feature/your-feature`
3. Commit your changes: `git commit -m 'Add your feature'`
4. Push the branch: `git push origin feature/your-feature`
5. Open a Pull Request

---

<<<<<<< HEAD
## 👨‍💻 Author

**Rishi Waghmare** — [@RishiWaghmare12](https://github.com/RishiWaghmare12)

---

<div align="center">
⭐ Star this repo if you find it helpful!
</div>
=======
## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.
>>>>>>> ddfb7ab10e5aaf1b9440e5740bce04fb485aee25
