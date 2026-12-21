<div align="center">

# 🌿 ECO FINDS

### Intelligent Sustainable Marketplace

*Shop Consciously. Live Sustainably. Build a Greener Tomorrow.*

![React](https://img.shields.io/badge/React-61DAFB?style=for-the-badge&logo=react&logoColor=black)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Python](https://img.shields.io/badge/Python-3776AB?style=for-the-badge&logo=python&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white)

[Overview](#-project-overview) • 
[Features](#-key-features) •
[Architecture](#-system-architecture) •
[Installation](#-getting-started) •
[Roadmap](#-future-roadmap)

</div>

---

## 🌍 Project Overview

**Eco Finds** is an intelligent full-stack e-commerce marketplace 
designed to promote sustainable consumption and a circular economy.

The platform enables users to discover, buy, sell, and exchange
pre-loved, refurbished, reusable, and upcycled products.

Unlike conventional marketplaces, Eco Finds integrates
machine learning-based recommendations, digital product
passports, smart pricing insights, and sustainability
transparency to support more informed purchasing decisions.

> A second life for products. A better future for our planet.

---

## ✨ Key Features

| Feature | Description |
|---------|-------------|
| 🛍️ Smart Marketplace | Search, browse, filter, and discover sustainable products. |
| 🤖 AI Recommendations | Content-based product recommendations using machine learning. |
| 📲 Digital Product Passport | QR-linked product information and lifecycle history. |
| 💰 Smart Pricing | Category-based price comparisons and pricing insights. |
| ♻️ Product Exchange | Exchange pre-loved products with other marketplace users. |
| 🌱 Claim Checker | Identify sustainability claims requiring supporting evidence. |
| 📊 Seller Dashboard | Manage product listings, quantity, and lifecycle records. |
| 🛒 Shopping Cart | Manage cart items and complete simulated checkout. |
| ❤️ Wishlist | Save products for future purchases. |
| ⭐ Product Reviews | Submit verified-purchase reviews. |
| 🎨 Dynamic Interface | Responsive design with dark and light modes. |
| 🔐 Authentication | JWT authentication and BCrypt password hashing. |

---

## 💡 Innovative Features

### 📲 Digital Product Passport

Every product has a QR-linked digital identity containing:

- Product information
- Material details
- Product condition
- Repair and refurbishment history
- Recorded lifecycle events
- Seller-provided sustainability evidence

### 🤖 Intelligent Recommendation Engine

Eco Finds uses content-based filtering to recommend relevant
products based on their descriptions and attributes.

The recommendation service uses:

- TF-IDF vectorization
- Cosine similarity
- Category-based matching
- Text feature extraction

### 🛡️ Sustainability Claim Checker

A rule-based analysis system identifies environmental claims
that may require additional supporting evidence.

### ♻️ Circular Exchange System

Users can exchange existing products rather than purchasing
new ones. Accepted exchange offers update product inventory
through transactional backend operations.

### 💰 Smart Price Insights

Users can compare product prices against similar category
listings to make more informed purchasing decisions.

---

## 🛠️ Technology Stack

### Frontend Development

![React](https://img.shields.io/badge/React-61DAFB?style=flat-square&logo=react&logoColor=black)
![TypeScript](https://img.shields.io/badge/TypeScript-3178C6?style=flat-square&logo=typescript&logoColor=white)
![Vite](https://img.shields.io/badge/Vite-646CFF?style=flat-square&logo=vite&logoColor=white)
![Tailwind CSS](https://img.shields.io/badge/Tailwind_CSS-06B6D4?style=flat-square&logo=tailwindcss&logoColor=white)
![Framer Motion](https://img.shields.io/badge/Framer_Motion-0055FF?style=flat-square&logo=framer&logoColor=white)

### Backend Development

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=flat-square&logo=springboot&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring_Security-6DB33F?style=flat-square&logo=springsecurity&logoColor=white)
![Hibernate](https://img.shields.io/badge/Hibernate-59666C?style=flat-square&logo=hibernate&logoColor=white)
![JWT](https://img.shields.io/badge/JWT-000000?style=flat-square&logo=jsonwebtokens)

### Artificial Intelligence & Machine Learning

![Python](https://img.shields.io/badge/Python-3776AB?style=flat-square&logo=python&logoColor=white)
![FastAPI](https://img.shields.io/badge/FastAPI-009688?style=flat-square&logo=fastapi&logoColor=white)
![Scikit Learn](https://img.shields.io/badge/Scikit_Learn-F7931E?style=flat-square&logo=scikitlearn&logoColor=white)
![NumPy](https://img.shields.io/badge/NumPy-013243?style=flat-square&logo=numpy&logoColor=white)

### Database & DevOps

![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=flat-square&logo=mysql&logoColor=white)
![H2](https://img.shields.io/badge/H2-Database-09476B?style=flat-square)
![Docker](https://img.shields.io/badge/Docker-2496ED?style=flat-square&logo=docker&logoColor=white)
![GitHub Actions](https://img.shields.io/badge/GitHub_Actions-2088FF?style=flat-square&logo=githubactions&logoColor=white)
![Maven](https://img.shields.io/badge/Apache_Maven-C71A36?style=flat-square&logo=apachemaven&logoColor=white)

---

## 🏗️ System Architecture

```mermaid
flowchart TD

    A["👤 Buyer / Seller"] --> B["🌐 React + TypeScript"]

    B --> C["⚙️ Spring Boot REST API"]

    C --> D["🔐 Authentication & Business Logic"]

    D --> E["📦 Product & Inventory Management"]
    D --> F["🛒 Orders & Exchange System"]
    D --> G["📲 Digital Product Passport"]

    E --> H[("🗄️ H2 / MySQL")]
    F --> H
    G --> H

    C --> I["🤖 FastAPI ML Service"]

    I --> J["TF-IDF Vectorization"]
    J --> K["Cosine Similarity"]
    K --> I

    style A fill:#DCFCE7,stroke:#22C55E,color:#14532D
    style B fill:#DBEAFE,stroke:#3B82F6,color:#1E3A8A
    style C fill:#D1FAE5,stroke:#10B981,color:#064E3B
    style H fill:#FEF3C7,stroke:#F59E0B,color:#78350F
    style I fill:#EDE9FE,stroke:#8B5CF6,color:#4C1D95
```

---

## 🧠 Machine Learning Workflow

```mermaid
flowchart LR

    A["Product Data"] --> B["Text Processing"]
    B --> C["TF-IDF Vectorization"]
    C --> D["Cosine Similarity"]
    D --> E["Ranked Product Recommendations"]

    style E fill:#DCFCE7,stroke:#22C55E,color:#14532D
```

The recommendation engine creates numerical representations of
product descriptions using TF-IDF and calculates cosine
similarity to identify relevant alternatives.

A category-based fallback is available when the separate
machine learning service is unavailable.

---

## 📸 Application Preview

<!-- Add actual application screenshots here.

### Homepage
![Homepage](screenshots/home.png)

### Product Marketplace
![Marketplace](screenshots/marketplace.png)

### Seller Dashboard
![Seller Dashboard](screenshots/seller-dashboard.png)

### Digital Product Passport
![Product Passport](screenshots/passport.png)

### Eco Lab
![Eco Lab](screenshots/eco-lab.png)

-->

---

## 🚀 Getting Started

### Prerequisites

- Java 21 JDK
- Python 3.13
- Node.js 22+ (for frontend development)
- Maven (for rebuilding the backend)
- Git
- Docker Desktop (optional)

### 1. Clone the Repository

```bash
git clone https://github.com/nmit-1NT23CS028/Eco-Finds.git
cd Eco-Finds
```

Open the project in VS Code:

```bash
code .
```

### 2. Verify Installed Technologies

```powershell
java -version
python --version
node -v
npm -v
git --version
```

### 3. Start the Application

Open Terminal 1:

```powershell
.\start-windows.bat
```

Open:

**http://localhost:8080**

The bundled application uses the H2 embedded database.
MySQL and Maven are not required for the quick-start setup.

### 4. Start the AI Recommendation Service

Open Terminal 2:

```powershell
cd ai-service
py -3.13 -m venv .venv
.\.venv\Scripts\python.exe -m pip install --upgrade pip
.\.venv\Scripts\python.exe -m pip install -r requirements.txt
.\.venv\Scripts\python.exe -m uvicorn app:app --port 8001
```

FastAPI Swagger documentation:

**http://localhost:8001/docs**

### 5. Start Frontend Development Server

Open Terminal 3:

```powershell
cd frontend
npm ci
npm run dev
```

Visit:

**http://localhost:5173**

Keep the backend and AI service running in their
respective terminals.

---

## 🐳 Docker Deployment

Start Docker Desktop and configure the environment variables:

```powershell
Copy-Item .env.example .env
```

Edit the database credentials and JWT secret in `.env`.

Run:

```bash
docker compose up --build
```

Stop the services:

```bash
docker compose down
```

Docker Compose provides the backend, MySQL database,
and FastAPI recommendation service.

Do not run the standalone services simultaneously
with Docker Compose on the same ports.

---

## 🔗 Application URLs

| Service | URL |
|---------|-----|
| Main Application | http://localhost:8080 |
| React Development Server | http://localhost:5173 |
| Backend Health Check | http://localhost:8080/api/health |
| AI API Documentation | http://localhost:8001/docs |
| AI Health Check | http://localhost:8001/health |

## 🔑 Demo Accounts

| Role | Email | Password |
|------|-------|----------|
| Buyer | buyer@ecofinds.demo | EcoBuyer123! |
| Seller | seller@ecofinds.demo | EcoSeller123! |

Demo accounts are intended for local testing only.

---

## 📂 Project Structure

```text
Eco-Finds/
│
├── frontend/                # React + TypeScript interface
│   ├── src/
│   ├── public/
│   └── package.json
│
├── backend/                 # Spring Boot application
│   ├── src/
│   ├── runtime/
│   └── pom.xml
│
├── ai-service/              # Machine learning service
│   ├── app.py
│   ├── requirements.txt
│   └── test_app.py
│
├── tests/                   # API integration tests
├── docs/                    # Technical documentation
├── .github/workflows/       # CI/CD workflow
├── compose.yaml             # Docker configuration
├── .env.example             # Environment template
├── start-windows.bat        # Windows launcher
└── README.md
```

---

## 🧪 Testing & Quality Assurance

- ✅ Frontend production build
- ✅ Java backend compilation
- ✅ API authentication and ownership validation
- ✅ Product management workflows
- ✅ Transactional checkout testing
- ✅ Inventory and exchange workflow testing
- ✅ Machine learning recommendation tests
- ✅ Verified-purchase review functionality

Run ML tests:

```powershell
cd ai-service
.\.venv\Scripts\python.exe -m pip install pytest
.\.venv\Scripts\python.exe -m pytest -q
```

The local H2 application and core API workflows have
been tested. Docker and MySQL configurations require
additional runtime verification.

---

## 🔐 Security & Reliability

- JWT-based authentication
- BCrypt password hashing
- Product ownership validation
- Protected backend operations
- Transactional inventory management
- Idempotent checkout operations
- Environment-based configuration

---

## 🌍 Sustainable Development Goals

Eco Finds contributes to the principles of the following
United Nations Sustainable Development Goals:

| SDG | Goal |
|-----|------|
| 🏙️ SDG 11 | Sustainable Cities and Communities |
| ♻️ SDG 12 | Responsible Consumption and Production |
| 🌱 SDG 13 | Climate Action |

---

## 🔮 Future Roadmap

- [ ] Redis-based distributed caching
- [ ] Real-time chat using WebSockets
- [ ] AI-powered product image classification
- [ ] Semantic search using vector embeddings
- [ ] Carbon footprint estimation
- [ ] Advanced admin and moderation dashboard
- [ ] Payment gateway integration
- [ ] Geolocation-based marketplace discovery
- [ ] Mobile application development
- [ ] Cloud deployment and horizontal scaling

---

## 📋 Project Status

Eco Finds is a functional full-stack MVP featuring
simulated checkout, product lifecycle tracking,
intelligent recommendations, and product exchanges.

Environmental claims are seller-provided. Transparency
scores represent information completeness rather than
independently verified environmental impact.

---

<div align="center">

## 👩‍💻 About the Developer

### Anshika

**Computer Science & Engineering Undergraduate**

Nitte Meenakshi Institute of Technology, Bengaluru

Passionate about Artificial Intelligence, Full-Stack
Development, Cloud Computing, and sustainable innovation.

[![GitHub](https://img.shields.io/badge/GitHub-Anshika-181717?style=for-the-badge&logo=github)](https://github.com/nmit-1NT23CS028)

---

### 🌿 Small choices. Meaningful impact.

*Built with innovation, inspired by sustainability.*

⭐ If you find this project interesting, consider starring the repository.

</div>
