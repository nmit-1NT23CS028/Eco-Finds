<div align="center">

# 🌿 ECO FINDS

### Intelligent Sustainable Marketplace

*Shop Consciously. Live Sustainably. Build a Greener Tomorrow.*

[![Live Demo](https://img.shields.io/badge/LIVE_DEMO-Explore_Eco_Finds-234D3C?style=for-the-badge&logo=render&logoColor=white)](https://eco-finds-mvdq.onrender.com)
[![GitHub](https://img.shields.io/badge/Source_Code-GitHub-181717?style=for-the-badge&logo=github)](https://github.com/nmit-1NT23CS028/Eco-Finds)

![React](https://img.shields.io/badge/React-61DAFB?style=flat-square&logo=react&logoColor=black)
![TypeScript](https://img.shields.io/badge/TypeScript-3178C6?style=flat-square&logo=typescript&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=flat-square&logo=springboot&logoColor=white)
![Java](https://img.shields.io/badge/Java-21-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Python](https://img.shields.io/badge/Python-3776AB?style=flat-square&logo=python&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?style=flat-square&logo=docker&logoColor=white)

[Overview](#-project-overview) •
[Features](#-key-features) •
[Architecture](#-system-architecture) •
[Installation](#-getting-started) •
[Deployment](#-cloud-deployment)

</div>

---

## 🌍 Project Overview

**Eco Finds** is an intelligent full-stack sustainable 
e-commerce marketplace designed to promote responsible 
consumption and a circular economy.

The platform enables users to discover, buy, sell, and exchange 
pre-loved, refurbished, reusable, and upcycled products.

Eco Finds combines traditional e-commerce functionality with 
machine learning-based recommendations, digital product 
passports, price intelligence, and sustainability transparency.

> A second life for products. A better future for our planet.

## 🌐 Live Demo

### [🚀 Launch Eco Finds](https://eco-finds-mvdq.onrender.com)

The React frontend and Spring Boot backend are successfully 
deployed on Render.

**Note:** The website uses free cloud hosting and may take 
some time to load after inactivity.

---

## ✨ Key Features

| Feature | Description |
|---------|-------------|
| 🛍️ Smart Marketplace | Discover, search, filter, and sort sustainable products. |
| 🤖 AI Recommendations | Content-based recommendations using TF-IDF and cosine similarity. |
| 📲 Digital Product Passport | QR-linked product information and lifecycle history. |
| 💰 Smart Pricing | Compare prices across similar category listings. |
| ♻️ Product Exchange | Exchange products through a circular marketplace workflow. |
| 🌱 Greenwashing Checker | Identify sustainability claims requiring supporting evidence. |
| 📊 Seller Dashboard | Manage products, inventory, and lifecycle records. |
| 🛒 Shopping Cart | Shopping bag and simulated checkout functionality. |
| ❤️ Wishlist | Save preferred products for future purchases. |
| ⭐ Reviews | Verified-purchase product reviews. |
| 🔐 Authentication | JWT-based authentication and BCrypt password hashing. |
| 🎨 Dynamic Interface | Responsive design with dark and light modes. |

---

## 💡 Innovation Highlights

### 📲 Digital Product Passport

Every product has a QR-linked digital identity containing:

- Product information
- Material and condition details
- Product lifecycle history
- Repair and refurbishment events
- Seller-provided sustainability evidence

### 🤖 Intelligent Recommendation Engine

The recommendation engine analyses product information 
using content-based filtering techniques:

- TF-IDF vectorization
- Cosine similarity
- Text feature extraction
- Category-based matching

The system generates ranked product alternatives and 
provides a fallback mechanism when the ML service 
is unavailable.

### ♻️ Circular Exchange System

Users can exchange their existing products instead of 
purchasing new ones. Accepted exchange offers update 
inventory through transactional backend operations.

### 🌱 Sustainability Transparency

The Eco Lab identifies sustainability claims that may 
require supporting evidence.

The transparency score measures product information 
completeness rather than independently verified 
environmental impact.

---

## 🛠️ Technology Stack

### Frontend

![React](https://img.shields.io/badge/React-61DAFB?style=flat-square&logo=react&logoColor=black)
![TypeScript](https://img.shields.io/badge/TypeScript-3178C6?style=flat-square&logo=typescript&logoColor=white)
![Vite](https://img.shields.io/badge/Vite-646CFF?style=flat-square&logo=vite&logoColor=white)
![Tailwind CSS](https://img.shields.io/badge/Tailwind_CSS-06B6D4?style=flat-square&logo=tailwindcss&logoColor=white)
![Framer Motion](https://img.shields.io/badge/Framer_Motion-0055FF?style=flat-square&logo=framer&logoColor=white)

### Backend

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
![Render](https://img.shields.io/badge/Render-Deployment-000000?style=flat-square&logo=render)
![GitHub Actions](https://img.shields.io/badge/GitHub_Actions-2088FF?style=flat-square&logo=githubactions&logoColor=white)

---

## 🏗️ System Architecture

```mermaid
flowchart TD

    A["👤 Buyer / Seller"] --> B["🌐 React + TypeScript Frontend"]

    B --> C["⚙️ Spring Boot REST API"]

    C --> D["🔐 Authentication & Business Logic"]

    D --> E["📦 Product & Inventory Management"]
    D --> F["🛒 Orders & Product Exchange"]
    D --> G["📲 Digital Product Passport"]

    E --> H[("🗄️ H2 / MySQL Database")]
    F --> H
    G --> H

    C --> I["🤖 FastAPI Recommendation Service"]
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
    D --> E["Ranked Recommendations"]

    style E fill:#DCFCE7,stroke:#22C55E,color:#14532D
```

The machine learning service converts product descriptions 
into numerical feature vectors and calculates similarity 
scores to recommend relevant product alternatives.

---

## 📸 Application Preview

<!-- Add actual application screenshots here.

### Marketplace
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

- Java 21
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

### 2. Verify Installations

```powershell
java -version
python --version
node -v
npm -v
git --version
```

### 3. Start the Full-Stack Application

Open Terminal 1:

```powershell
.\start-windows.bat
```

Open the application at:

**http://localhost:8080**

The bundled application uses an embedded H2 database. 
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

Frontend development URL:

**http://localhost:5173**

Keep the backend and AI service running in their 
respective terminals.

### 6. Rebuild the Java Backend

Install JDK 21 and Maven, then run:

```powershell
cd frontend
npm ci
npm run build
cd ..
New-Item -ItemType Directory -Force backend\src\main\resources\static | Out-Null
Copy-Item frontend\dist\* backend\src\main\resources\static -Recurse -Force
mvn -B -f backend\pom.xml clean package
cd backend
java -jar target\ecofinds.jar
```

---

## 🐳 Docker Deployment

Start Docker Desktop and create the environment file:

```powershell
Copy-Item .env.example .env
```

Configure fresh database credentials and a JWT secret 
in the `.env` file.

Start the Docker services:

```bash
docker compose up --build
```

Stop the services:

```bash
docker compose down
```

Docker Compose provides the Spring Boot backend, 
MySQL database, and FastAPI recommendation service.

Do not run standalone services simultaneously with 
Docker Compose on the same ports.

---

## ☁️ Cloud Deployment

Eco Finds is deployed on **Render** using Docker.

| Configuration | Value |
|---------------|-------|
| Platform | Render |
| Runtime | Docker |
| Backend | Java 21 / Spring Boot |
| Root Directory | `backend` |
| Dockerfile | `./Dockerfile` |
| Health Check | `/api/health` |
| Database | H2 |
| Main Deployment Status | Successfully deployed |

### 🌐 Production Demo URL

**https://eco-finds-mvdq.onrender.com**

The optional AI service can be deployed independently 
and connected using the `AI_URL` environment variable.

Its public deployment URL has not yet been confirmed.

---

## 🔗 Application URLs

| Service | URL |
|---------|-----|
| Live Website | https://eco-finds-mvdq.onrender.com |
| Local Application | http://localhost:8080 |
| Frontend Development | http://localhost:5173 |
| Backend Health Check | http://localhost:8080/api/health |
| AI API Documentation | http://localhost:8001/docs |
| AI Health Check | http://localhost:8001/health |

## 🔑 Demo Credentials

| Role | Email | Password |
|------|-------|----------|
| Buyer | buyer@ecofinds.demo | EcoBuyer123! |
| Seller | seller@ecofinds.demo | EcoSeller123! |

These are public demonstration accounts. Use fictional 
information only.

---

## 📂 Project Structure

```text
Eco-Finds/
│
├── frontend/               # React + TypeScript interface
│   ├── src/
│   ├── public/
│   └── package.json
│
├── backend/                # Java Spring Boot backend
│   ├── src/
│   ├── runtime/
│   ├── Dockerfile
│   └── pom.xml
│
├── ai-service/             # FastAPI ML service
│   ├── app.py
│   ├── requirements.txt
│   ├── test_app.py
│   └── Dockerfile
│
├── tests/                  # API integration tests
├── docs/                   # Technical documentation
├── .github/workflows/      # CI/CD
├── compose.yaml
├── .env.example
├── start-windows.bat
├── start-linux.sh
└── README.md
```

---

## 🧪 Testing & Quality Assurance

- ✅ Frontend production build
- ✅ Java backend compilation
- ✅ REST API integration testing
- ✅ Authentication and ownership validation
- ✅ Product management and inventory testing
- ✅ Transactional checkout validation
- ✅ Product exchange workflow testing
- ✅ Machine learning recommendation tests
- ✅ Successful Render deployment

Run ML tests:

```powershell
cd ai-service
.\.venv\Scripts\python.exe -m pip install pytest
.\.venv\Scripts\python.exe -m pytest -q
```

The H2-based application and core API workflows have 
been tested. MySQL and Docker Compose configurations 
require additional runtime verification.

---

## 🔐 Security Features

- Signed and expiring JWT authentication
- BCrypt password hashing
- Protected backend operations
- Product ownership validation
- Idempotent checkout requests
- Transactional inventory management
- Environment-based configuration

---

## 🌍 Sustainability Impact

Eco Finds explores the principles of the following
United Nations Sustainable Development Goals:

| SDG | Objective |
|-----|-----------|
| 🏙️ SDG 11 | Sustainable Cities and Communities |
| ♻️ SDG 12 | Responsible Consumption and Production |
| 🌱 SDG 13 | Climate Action |

---

## 🔮 Future Roadmap

- [ ] Redis-based distributed caching
- [ ] WebSocket-based real-time communication
- [ ] AI-powered product image classification
- [ ] Semantic search using vector embeddings
- [ ] Carbon footprint estimation
- [ ] Digital payments integration
- [ ] Advanced admin and moderation dashboard
- [ ] Geolocation-based product discovery
- [ ] Mobile application
- [ ] Durable cloud database and production security review

---

## 📋 Project Status

Eco Finds is a functional full-stack portfolio MVP with 
a responsive marketplace, simulated checkout, lifecycle 
tracking, and intelligent product insights.

Product images and claims are illustrative. Environmental 
claims are seller-provided, and transparency scores do 
not represent verified environmental impact.

The free cloud database may reset after a restart or 
redeployment. No actual payments or shipping are processed.

---

<div align="center">

## 👩‍💻 About the Developer

### Anshika

**Computer Science & Engineering Undergraduate**

Nitte Meenakshi Institute of Technology, Bengaluru

Passionate about Artificial Intelligence, Software 
Engineering, Cloud Computing, and sustainable innovation.

[![GitHub](https://img.shields.io/badge/GitHub-Anshika-181717?style=for-the-badge&logo=github)](https://github.com/nmit-1NT23CS028)

[![Live Demo](https://img.shields.io/badge/Eco_Finds-Live_Demo-234D3C?style=for-the-badge&logo=render&logoColor=white)](https://eco-finds-mvdq.onrender.com)

---

### 🌿 Small choices. Meaningful impact.

*Built with innovation, inspired by sustainability.*

⭐ If you find this project interesting, consider starring the repository.

</div>
