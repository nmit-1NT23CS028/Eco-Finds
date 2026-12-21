# Eco Finds — Intelligent Sustainable Marketplace

**Shop consciously. Live sustainably.**

An interview-ready full-stack marketplace for second-hand, repaired, upcycled and reusable goods. It includes a working React/TypeScript web app, Java 21 Spring Boot REST API, embedded H2 database for quick-start, MySQL Docker configuration, and a separate FastAPI/scikit-learn recommendation service.

## Quick start (Windows / VS Code)

1. Extract this ZIP (keep the folders intact) and open the extracted `eco-finds` folder in VS Code.
2. Java **21** is required. Verify:
   ```powershell
   java -version
   ```
3. In VS Code's PowerShell terminal, run:
   ```powershell
   .\start-windows.bat
   ```
4. Open **http://localhost:8080**. The compiled frontend and Java runtime libraries are included; no npm, Maven, or MySQL installation is needed for this quick start. The H2 database persists in `backend/data/`. If port 8080 is busy, run `$env:PORT="8081"` before starting, then open http://localhost:8081.

On Linux/macOS use `bash start-linux.sh` after installing Java 21.
The bundled Java classes and libraries were compiled/tested against Java 21. A Java runtime itself is not included.

### Demo sign-in
The app includes a local sample catalog. Choose **Sign in → Demo buyer** or **Demo seller**, or use these credentials manually:
| Role | Email | Password |
|---|---|---|
| Buyer | buyer@ecofinds.demo | EcoBuyer123! |
| Seller | seller@ecofinds.demo | EcoSeller123! |

You can also create your own account. This demo deliberately allows each user to buy and sell.

## Enable the actual ML service (optional, recommended for interviews)

In a **second VS Code terminal**, starting in the project root:

```powershell
cd ai-service
py -3.13 -m venv .venv
.\.venv\Scripts\python.exe -m pip install --upgrade pip
.\.venv\Scripts\python.exe -m pip install -r requirements.txt
.\.venv\Scripts\python.exe -m uvicorn app:app --port 8001
```

No activation command is necessary, so PowerShell execution-policy restrictions on Activate.ps1 don't matter. Open **http://localhost:8001/docs** for FastAPI's interactive API documentation. Keep this terminal running. You can now open any listing → Smart insights and see the TF-IDF cosine-similarity method where same-category alternatives are available. Without ML service, the Java API still returns same-category/price matching.

## Frontend development / Java source development

To edit the React source and use hot reload:
```powershell
cd frontend
npm ci
npm run dev
```
Open **http://localhost:5173**; keep the backend running at port 8080. For this path install Node.js 22+.

To rebuild the full Spring Boot JAR from source (requires **JDK 21** and **Maven 3.9+**):
```powershell
cd frontend
npm ci
npm run build
cd ..
New-Item -ItemType Directory -Force backend\src\main\resources\static | Out-Null
Copy-Item frontend\dist\* backend\src\main\resources\static -Recurse -Force
cd backend
mvn clean package
java -jar target/ecofinds.jar
```
The provided quick-start launcher uses bundled precompiled classes rather than that Maven target. Use the JAR commands above after editing source code.

## MySQL + Docker Compose (optional)

Requires Docker Desktop. From the root:
```powershell
Copy-Item .env.example .env
# Edit .env with fresh local secrets
docker compose up --build
```
UI: http://localhost:8080. AI documentation: http://localhost:8001/docs. The Compose profile uses MySQL instead of the embedded H2 database. The Docker/MySQL path is configured but not executed in the build environment; verify it on a Docker-capable machine.

## Features
- Home, live marketplace with search/category/condition/price filters, favorites, dark mode.
- Buyer/seller account registration with BCrypt password hashing and expiring signed JWTs.
- Seller studio: create/edit/archive products, update quantity, append inspection/repair history.
- Shopping bag, transaction-safe stock decrement, idempotent simulated checkout, and order history.
- Digital product passport: public QR-linked product details, recorded lifecycle events, seller evidence.
- Smart alternatives: TF-IDF and cosine similarity in Python; fallback category/price matching.
- Price insights: median of comparable category listings, not an appraisal.
- Transparency score: information-completeness score, not a measured environmental-impact score.
- Swap workflow: create an exchange offer; recipient accepts/rejects; sender cancels; inventory updates on acceptance.
- Verified-purchase product reviews and evidence-based wording flagger (heuristic Eco Lab claim checker).

## Interview demo walkthrough
1. Sign in as demo buyer and save an item, add it to the bag, and confirm the demo order.
2. Show order history and the now-reduced stock.
3. Open a product passport. Demonstrate QR and lifecycle events.
4. Start the AI service and check Smart insights. Explain TF-IDF/cosine similarity.
5. Create or edit a listing in Seller Studio, record a repair/inspection event, and inspect its passport.
6. Submit an exchange offer from the buyer account using the buyer’s book listing; sign in as seller and accept it.
7. Test “Our product is carbon neutral” in Eco Lab. Explain why claims need supporting evidence.

## Development structure
```
eco-finds/
  frontend/          React, TypeScript, Vite, Tailwind, Framer Motion, Lucide
  backend/           Spring Boot, Java, JPA, Hibernate, BCrypt/JWT
    src/             Java source and frontend static build
    runtime/         compiled classes + runtime dependency jars
  ai-service/        FastAPI and scikit-learn TF-IDF
  tests/             API smoke-test script
  docs/              architecture, photo credits
  compose.yaml       MySQL, backend, AI service
  start-windows.bat  one-command Windows quick start
```

## Testing
The React production build and Java compilation were completed. The bundled Java runtime was started using a disposable H2 database. API smoke tests passed for health, registration, login, product catalog, passport, insights, wishlist, checkout with replayed idempotency key, verified review, seller listing, ownership checks, lifecycle history, exchange acceptance, claims checker and unauthorized access. Three Python recommendation test cases passed. Docker/MySQL and the Maven packaging path have not been run to completion in this environment.

To rerun API smoke tests, start a disposable backend (do not test against your usual local database):
```powershell
cd backend
java -cp "runtime/classes;runtime/lib/*" com.ecofinds.EcoFinds --spring.datasource.url=jdbc:h2:mem:qa
```
In another terminal at the project root:
```powershell
python tests/smoke.py
```
AI tests: in ai-service, install pytest into the AI environment, then run `python -m pytest -q`.

## Scope and limitations

This is a functional MVP, not a production commerce service. Checkout is simulated; there is no payment collection, delivery, live chat, account recovery, or independent sustainability certification. Demo product images and seller claims are illustrative. Redis caching, WebSockets/notifications, vector-embedding semantic search, admin/moderation dashboard, full payment processing and advanced production security are future work, not falsely implemented. The UI uses component state and native fetch rather than every requested frontend library. Default seeded users and passwords are for a local demo only. Do not expose the demo to the public internet unchanged.

See `docs/ARCHITECTURE.md` for design choices and `docs/PHOTO_CREDITS.md` for the image sources.
