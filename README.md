# 🌿 Eco Finds — Intelligent Sustainable Marketplace

### Shop consciously. Live sustainably.

Eco Finds is a full-stack sustainable e-commerce marketplace that promotes 
a circular economy by enabling users to buy, sell, and exchange pre-loved, 
refurbished, reusable, and upcycled products.

The platform integrates traditional e-commerce functionality with machine 
learning-based recommendations, digital product passports, smart pricing 
insights, and sustainability transparency.

---

## 🚀 Features

- JWT-based user authentication
- Product search, filtering, and sorting
- Seller dashboard and inventory management
- Shopping cart and simulated checkout
- AI-powered product recommendations
- QR-based Digital Product Passport
- Product lifecycle history tracking
- Smart price comparison
- Greenwashing claim checker
- Product exchange and swap system
- Wishlist, order history, and product reviews
- Responsive interface with dark and light modes

## 🛠️ Technology Stack

| Component | Technologies |
|-----------|--------------|
| Frontend | React.js, TypeScript, Vite, Tailwind CSS |
| Backend | Java 21, Spring Boot, Spring Security |
| ORM | Hibernate, JPA |
| Database | H2, MySQL |
| AI/ML | Python, Scikit-learn, TF-IDF, Cosine Similarity |
| AI API | FastAPI, Uvicorn |
| Authentication | JWT, BCrypt |
| DevOps | Docker, Docker Compose, GitHub Actions |

## 🏗️ System Architecture

```mermaid
flowchart LR
    A[React Frontend] --> B[Spring Boot REST API]
    B --> C[Authentication and Business Logic]
    C --> D[(H2 / MySQL)]
    B --> E[FastAPI ML Service]
    E --> F[TF-IDF and Cosine Similarity]
```

---

## ⚙️ Installation and Setup

### Step 1: Clone the Repository

```bash
git clone https://github.com/nmit-1NT23CS028/Eco-Finds.git
cd Eco-Finds
```

Open the project in VS Code:

```bash
code .
```

### Step 2: Install Prerequisites

Install Java 21, Python 3.13, Node.js, and Git.

Windows installation commands:

```powershell
winget install --id EclipseAdoptium.Temurin.21.JDK -e
winget install --id OpenJS.NodeJS.LTS -e
winget install --id Git.Git -e
```

Restart VS Code and verify the installations:

```powershell
java -version
python --version
node -v
npm -v
git --version
```

### Step 3: Run the Backend and Application

Open Terminal 1 in the project root:

```powershell
.\start-windows.bat
```

The application starts on:

http://localhost:8080

The bundled application uses an embedded H2 database, so 
MySQL and Maven are not required for the quick-start setup.

### Step 4: Run the AI Recommendation Service

Open Terminal 2 in VS Code:

```powershell
cd ai-service
py -3.13 -m venv .venv
.\.venv\Scripts\python.exe -m pip install --upgrade pip
.\.venv\Scripts\python.exe -m pip install -r requirements.txt
.\.venv\Scripts\python.exe -m uvicorn app:app --port 8001
```

AI Swagger documentation:

http://localhost:8001/docs

### Step 5: Run the Frontend in Development Mode

Open Terminal 3:

```powershell
cd frontend
npm ci
npm run dev
```

Frontend development URL:

http://localhost:5173

Keep the backend and AI service running in their 
respective terminals.

---

## 🐳 Docker Deployment

Install Docker Desktop:

```powershell
winget install --id Docker.DockerDesktop -e
```

Start Docker Desktop. From the project root:

```powershell
Copy-Item .env.example .env
```

Configure database passwords and the JWT secret in `.env`.

```powershell
docker compose up --build
```

To stop the application:

```powershell
docker compose down
```

Docker Compose provides the backend, MySQL database, 
and AI recommendation service.

Do not run the standalone backend or AI service 
simultaneously with Docker Compose on the same ports.

## 🔗 Application URLs

| Service | URL |
|---------|-----|
| Main Application | http://localhost:8080 |
| Frontend Development | http://localhost:5173 |
| AI Swagger Documentation | http://localhost:8001/docs |
| Backend Health Check | http://localhost:8080/api/health |
| AI Health Check | http://localhost:8001/health |

## 🔑 Demo Credentials

| Account | Email | Password |
|---------|-------|----------|
| Buyer | buyer@ecofinds.demo | EcoBuyer123! |
| Seller | seller@ecofinds.demo | EcoSeller123! |

These credentials are intended only for local demonstrations.

---

## 🧠 Machine Learning Implementation

The recommendation system uses content-based filtering 
to identify relevant products.

1. Extract relevant product descriptions and attributes.
2. Convert textual information into numerical vectors 
   using TF-IDF.
3. Calculate similarity scores using cosine similarity.
4. Rank relevant product alternatives.
5. Return recommendations through the FastAPI service.

## 🧪 Testing

Test the recommendation engine:

```powershell
cd ai-service
.\.venv\Scripts\python.exe -m pip install pytest
.\.venv\Scripts\python.exe -m pytest -q
```

The project includes frontend build verification, 
backend API smoke tests, authentication validation, 
transactional checkout tests, and ML recommendation tests.

## 📁 Project Structure

```text
Eco-Finds/
├── frontend/
├── backend/
├── ai-service/
├── tests/
├── docs/
├── .github/workflows/
├── compose.yaml
├── start-windows.bat
└── README.md
```

## 🔮 Future Enhancements

- Redis-based distributed caching
- WebSocket-based real-time communication
- AI-powered image classification
- Vector-based semantic search
- Carbon footprint estimation
- Payment gateway integration
- Advanced admin dashboard
- Cloud-native deployment

## 📋 Project Status

Functional full-stack MVP with simulated checkout.

The local H2 application and core API workflows have been 
tested. Docker and MySQL configurations are provided but 
require additional runtime verification.

Sustainability scores represent information completeness, 
not independently verified environmental impact.

---

## 👩‍💻 Developer

**Anshika**

Computer Science and Engineering  
Nitte Meenakshi Institute of Technology, Bengaluru

GitHub: https://github.com/nmit-1NT23CS028

⭐ Building sustainable solutions through technology.
