# 🏛️ Pariyojna Nirikshan — Proposal Monitoring & Tracking System
**Ministry of Tourism, Govt. of India | B.Tech Final Year Project | SKIT Jaipur 2025–26**

Team: Hardik Gupta (22ESKIT051) · Gagan Rawat (22ESKIT043) · Harishnath (22ESKIT052)

---

## ⚡ QUICK START (5 Minutes)

### Option A — Docker Compose (Easiest, everything runs together)
```bash
git clone <your-repo>
cd pariyojna-nirikshan
docker-compose up --build
```
- Frontend → http://localhost:3000
- Backend API → http://localhost:8080
- Swagger UI → http://localhost:8080/swagger-ui.html

### Option B — Run Manually (for development)

#### Step 1 — Start PostgreSQL
```bash
# Using Docker just for DB:
docker run -d --name pn-db \
  -e POSTGRES_DB=pariyojna_nirikshan \
  -e POSTGRES_USER=pn_user \
  -e POSTGRES_PASSWORD=pn_password \
  -p 5432:5432 \
  postgres:15-alpine
```

#### Step 2 — Run Backend
```bash
cd backend
# On Windows:
mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=dev
# On Mac/Linux:
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```
Backend starts at: http://localhost:8080

#### Step 3 — Run Frontend
```bash
cd frontend
npm install
npm run dev
```
Frontend starts at: http://localhost:5173

---

## 🔑 DEFAULT LOGIN CREDENTIALS

| Role | Username | Password |
|------|----------|----------|
| Admin | `admin` | `Admin@123` |
| Reviewer | `reviewer1` | `Reviewer@123` |
| Register as Officer | Use /register | Set any password |

---

## 📁 PROJECT STRUCTURE

```
pariyojna-nirikshan/
├── backend/                    ← Spring Boot 3.2 + Java 17
│   ├── src/main/java/com/pn/
│   │   ├── config/             ← Security, WebSocket, OpenAPI configs
│   │   ├── controller/         ← REST API controllers
│   │   ├── domain/entity/      ← JPA entities
│   │   ├── domain/enums/       ← Enums (ProposalStatus, Priority, etc.)
│   │   ├── dto/                ← Request/Response DTOs
│   │   ├── exception/          ← Global exception handling
│   │   ├── repository/         ← Spring Data JPA repositories
│   │   ├── scheduler/          ← Scheduled tasks (overdue check)
│   │   ├── security/           ← JWT, UserDetails, Filter
│   │   ├── service/            ← Business logic
│   │   └── util/               ← Helpers (proposal number generator)
│   └── src/main/resources/
│       ├── db/migration/       ← Flyway SQL migrations (V1–V4)
│       └── application*.properties
│
├── frontend/                   ← React 18 + Vite + Tailwind CSS
│   └── src/
│       ├── api/                ← Axios API clients
│       ├── components/         ← Reusable UI components
│       ├── hooks/              ← Custom hooks (useAuth, useWebSocket)
│       ├── pages/              ← All page components
│       ├── routes/             ← Protected route wrapper
│       ├── store/              ← Redux Toolkit (auth, notifications)
│       └── App.jsx             ← Main router
│
├── docker-compose.yml          ← One command to run everything
├── .env.example                ← Copy this to .env and fill values
└── README.md
```

---

## 🔌 KEY API ENDPOINTS

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/v1/auth/login | Login |
| POST | /api/v1/auth/register | Register |
| GET | /api/v1/proposals | List/Search proposals |
| POST | /api/v1/proposals | Create proposal (Officer) |
| GET | /api/v1/proposals/{id} | Get proposal detail |
| PATCH | /api/v1/proposals/{id}/status | Change status |
| PATCH | /api/v1/proposals/{id}/assign | Assign reviewer (Admin) |
| GET | /api/v1/dashboard/stats | Dashboard statistics |
| GET | /api/v1/ministries | List ministries |
| GET | /api/v1/schemes | List schemes |
| GET | /api/v1/notifications | Get notifications |
| GET | /api/v1/admin/audit-logs | Audit trail (Admin) |

Full API docs: http://localhost:8080/swagger-ui.html

---

## 👥 USER ROLES

| Role | Can Do |
|------|--------|
| **ROLE_ADMIN** | Everything — manage users, assign reviewers, view all |
| **ROLE_MINISTRY_OFFICER** | Submit proposals, track own proposals |
| **ROLE_REVIEWER** | Review assigned proposals, update status |
| **ROLE_DECISION_MAKER** | View all, generate reports, override decisions |

---

## 🗄️ DATABASE

Tables created automatically by Flyway on startup:
- `users`, `roles`, `user_roles`, `refresh_tokens`
- `ministries`, `schemes`
- `proposals`, `proposal_status_history`
- `proposal_comments`, `proposal_documents`
- `notifications`, `audit_logs`

---

## 🚀 DEPLOYMENT (Render.com — Free)

1. Push code to GitHub
2. Create a **PostgreSQL** database on Render → copy `DATABASE_URL`
3. Create a **Web Service** for backend:
   - Build Command: `cd backend && mvn package -DskipTests`
   - Start Command: `java -jar backend/target/*.jar`
   - Add env vars from `.env.example`
4. Create a **Static Site** for frontend:
   - Build Command: `cd frontend && npm install && npm run build`
   - Publish Directory: `frontend/dist`
   - Add env var: `VITE_API_BASE_URL=https://your-backend.onrender.com/api/v1`

---

## ⚙️ TECHNOLOGIES

**Backend:** Java 17, Spring Boot 3.2, Spring Security + JWT, PostgreSQL, Flyway, WebSocket (STOMP), Hibernate JPA, Swagger/OpenAPI

**Frontend:** React 18, Vite, Tailwind CSS, Redux Toolkit, Axios, Recharts, React Hook Form, SockJS/STOMP, React Router v6

**DevOps:** Docker, Docker Compose, GitHub Actions
