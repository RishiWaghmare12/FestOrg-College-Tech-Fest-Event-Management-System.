# 🎪 FestOrg - College Festival Management Platform

<div align="center">

![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen?style=for-the-badge&logo=spring)
![React](https://img.shields.io/badge/React-18.x-blue?style=for-the-badge&logo=react)
![Docker](https://img.shields.io/badge/Docker-Ready-2496ED?style=for-the-badge&logo=docker)
![AWS](https://img.shields.io/badge/AWS-Secrets%20Manager-FF9900?style=for-the-badge&logo=amazonaws)
![License](https://img.shields.io/badge/License-MIT-yellow?style=for-the-badge)

**A full-stack web application for managing college festivals, events, and program bookings.**

[Features](#-features) • [Tech Stack](#-tech-stack) • [Quick Start](#-quick-start) • [Deployment](#-deployment) • [API Documentation](#-api-documentation)

</div>

---

## ✨ Features

### 🎓 For Students
- Browse and discover college festivals
- Book programs and events
- Group booking support
- Payment integration with Razorpay
- Email confirmation for bookings

### 🏫 For Colleges
- Create and manage festivals
- Add programs with pricing
- Track bookings and attendance
- Export booking data to Excel

### 👨‍💼 For Admins
- Approve/reject festival requests
- Manage users and colleges
- Platform-wide analytics

---

## 🛠 Tech Stack

### Backend
| Technology | Purpose |
|------------|---------|
| Java 21 | Runtime |
| Spring Boot 3.x | Framework |
| Spring Security | Authentication |
| Spring Data JPA | Database ORM |
| MySQL | Database |
| AWS Secrets Manager | Credentials Management |

### Frontend
| Technology | Purpose |
|------------|---------|
| React 18 | UI Framework |
| TypeScript | Type Safety |
| Vite | Build Tool |
| Tailwind CSS | Styling |
| React Router | Navigation |

### DevOps
| Technology | Purpose |
|------------|---------|
| Docker | Containerization |
| Docker Compose | Multi-container orchestration |
| Docker Hub | Container Registry |
| Nginx | Static file serving |

---

## 🚀 Quick Start

### Prerequisites
- Docker & Docker Compose
- AWS Account (for Secrets Manager)
- Git

### Run with Docker Compose

```bash
# Clone the repository
git clone https://github.com/krishnarane2005/FestOrg.git
cd FestOrg

# Create environment file
cp .env.example .env

# Edit .env with your AWS credentials
# AWS_ACCESS_KEY_ID=your_key
# AWS_SECRET_ACCESS_KEY=your_secret
# AWS_REGION=us-east-1

# Build and run
docker compose up --build
```

---

## 🌐 Access the Application

| Service | URL |
|---------|-----|
| Frontend | http://localhost:3005 |
| Backend API | http://localhost:3048 |

---

## 📁 Project Structure

```
FestOrg/
├── backend/                    # Spring Boot backend
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/          # Java source files
│   │   │   └── resources/     # Configuration files
│   │   └── test/              # Test files
│   ├── Dockerfile             # Backend container config
│   └── pom.xml                # Maven dependencies
│
├── frontend/                   # React frontend
│   ├── src/
│   │   ├── components/        # Reusable components
│   │   ├── pages/             # Page components
│   │   ├── context/           # React context
│   │   └── utils/             # Utility functions
│   ├── Dockerfile             # Frontend container config
│   ├── nginx.conf             # Nginx configuration
│   └── package.json           # npm dependencies
│
├── docker-compose.yml          # Docker Compose configuration
├── .env.example                # Environment template
└── README.md
```

---

## 🔐 AWS Secrets Manager Setup

This application uses AWS Secrets Manager for secure credential storage.

### Required Secrets

| Secret Name | Keys |
|-------------|------|
| `prod/festorg/db` | `username`, `password`, `host`, `port`, `dbname` |
| `prod/festorg/razorpay` | `key`, `secret` |
| `prod/festorg/mail` | `username`, `password` |

### IAM Policy for Application

```json
{
    "Version": "2012-10-17",
    "Statement": [
        {
            "Effect": "Allow",
            "Action": "secretsmanager:GetSecretValue",
            "Resource": [
                "arn:aws:secretsmanager:us-east-1:*:secret:prod/festorg/*"
            ]
        }
    ]
}
```

---

## 🚢 Deployment

### Pull from Docker Hub

```bash
docker pull krishnarane2005/festorg-backend:v1.0
docker pull krishnarane2005/festorg-frontend:v1.0
```

### Run with Docker Compose

```bash
# Create environment file with your AWS credentials
cp .env.example .env

# Start the application
docker compose up
```

---

## 📡 API Documentation

### Authentication

| Endpoint | Method | Description |
|----------|--------|-------------|
| `/api/auth/login` | POST | User login |
| `/api/auth/forgot-password` | POST | Password reset request |
| `/api/auth/reset-password` | POST | Reset password |

### Students

| Endpoint | Method | Description |
|----------|--------|-------------|
| `/api/students/register` | POST | Student registration |
| `/api/students/{id}` | GET | Get student details |

### Fests

| Endpoint | Method | Description |
|----------|--------|-------------|
| `/api/public/fests` | GET | List all public fests |
| `/api/fests/{id}` | GET | Get fest details |
| `/api/fests/{id}/programs` | GET | Get fest programs |

### Bookings

| Endpoint | Method | Description |
|----------|--------|-------------|
| `/api/bookings/create-order` | POST | Create Razorpay order |
| `/api/bookings/confirm` | POST | Confirm booking |

---

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

---

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## 👨‍💻 Author

**Krishna Rane**

- GitHub: [@krishnarane2005](https://github.com/krishnarane2005)

---

<div align="center">

⭐ Star this repo if you find it helpful!

</div>
