# Company Expense Management System

A full‑stack example app with a Java Servlet backend (JDBC + MySQL) and a React (Vite) frontend.

- Backend: Java Servlets running in a servlet container (e.g., Apache Tomcat)
- Database: MySQL
- Frontend: React 18 + Vite

---

## Prerequisites

- Java 17 (recommended) or Java 11
- Apache Tomcat 9 or 10 (localhost:8080 assumed)
- MySQL 8 (localhost:3306 assumed)
- Node.js 18+ and npm 9+
- Windows PowerShell (commands below use PowerShell)

---

## 1) Backend configuration (MySQL + config)

1. Start MySQL and create the database:

```powershell
mysql -u root -p -e "CREATE DATABASE IF NOT EXISTS company_expense CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;"
```

2. Import schema and seed data:

```powershell
# From repo root
mysql -u root -p company_expense < "backend/src/main/java/com/companyexpense/webapp/WEB-INF/schema.sql"
mysql -u root -p company_expense < "backend/src/main/java/com/companyexpense/webapp/WEB-INF/seed.sql"
```

3. Update DB credentials in `backend/src/main/java/com/companyexpense/webapp/WEB-INF/app-config.properties`:

```
db.driver=com.mysql.cj.jdbc.Driver
db.url=jdbc:mysql://localhost:3306/company_expense?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
db.username=root
db.password=change_me

# CORS (frontend dev server)
cors.origin=http://localhost:3000
```

- Change `db.password` to your local MySQL root (or another user) password.
- Keep `cors.origin` aligned to your frontend dev server.

---

## 2) Running the backend (Tomcat)

This project is a plain Servlet app (no Maven/Gradle files included). You have a few options:

- Option A: Import into IntelliJ IDEA (Ultimate) or Eclipse and build a WAR artifact, then deploy to Tomcat.
- Option B: Create a simple directory-based deployment in Tomcat’s `webapps`.

### Option A: IDE build and deploy (recommended)

1. Open the `backend` project in your IDE as a Java project.
2. Configure an Artifact (WAR) that includes:
   - Compiled classes from `backend/src/main/java`
   - Resources under `backend/src/main/java/com/companyexpense/webapp` as the web root (`/`), ensuring `WEB-INF/web.xml` is at `WEB-INF/web.xml` in the WAR.
3. Run a Tomcat configuration from the IDE and deploy the WAR.

If successful, the backend base URL will be `http://localhost:8080`.

### Option B: Manual directory deployment (advanced)

If your Tomcat supports exploded deployments, you can create a folder `CompanyExpense` under `TOMCAT_HOME/webapps` with this structure:

```
TOMCAT_HOME/webapps/CompanyExpense/
  WEB-INF/
    web.xml
    app-config.properties
  WEB-INF/classes/        (compiled .class files mirror the package structure)
```

Steps outline:
- Compile Java sources to `WEB-INF/classes` with the same package paths as in `src/main/java`.
- Copy `backend/src/main/java/com/companyexpense/webapp/WEB-INF/*` to `WEB-INF/` in the deployment.
- Ensure `mysql-connector-j` JAR is available on Tomcat’s classpath (e.g., drop into `TOMCAT_HOME/lib`).
- Start Tomcat; app should be at `http://localhost:8080`.

Note: You must include all runtime dependencies (at least MySQL Connector/J) on the server classpath.

---

## 3) Running the frontend (Vite)

From the `frontend` directory:

```powershell
cd "frontend"
npm install
npm run dev
```

The frontend dev server runs at `http://localhost:3000`.

The frontend expects the backend at `http://localhost:8080` (see `frontend/src/services/api.js`). Make sure Tomcat is running and reachable.

---

## 4) Testing the API quickly

With Tomcat running and DB seeded, try:

```powershell
# Health-ish check: CORS preflight returns 200 with headers
curl -i -X OPTIONS http://localhost:8080/api/auth/login

# Example login (adjust to a seeded user from seed.sql)
curl -i -H "Content-Type: application/json" -d '{"email":"admin@company.com","password":"admin123"}' http://localhost:8080/api/auth/login
```

If login succeeds, you should get a JSON response and a session cookie (credentials are included by the frontend).

---

## 5) Common issues and fixes

- MySQL driver not found: Add `mysql-connector-j-8.x.x.jar` to `TOMCAT_HOME/lib` and restart Tomcat.
- DB connection failed: Verify `db.url`, `db.username`, `db.password`. Ensure DB is running and schema/seed applied.
- CORS blocked in browser: Ensure `cors.origin` in `app-config.properties` matches `http://localhost:3000` and restart Tomcat.
- 404 on API routes: Confirm `WEB-INF/web.xml` is included in the deployment and servlet/filter classes are compiled and on the classpath.

---

## 6) Production build

- Frontend: `cd frontend && npm run build` produces static assets in `dist/`.
- Backend: Build a WAR via your IDE/build tool and deploy to your production Tomcat.

---

## Project structure (key parts)

- `backend/src/main/java/com/companyexpense/controller/*`: Servlets
- `backend/src/main/java/com/companyexpense/controller/filter/*`: CORS/Auth filters
- `backend/src/main/java/com/companyexpense/controller/listener/AppContextListener.java`: Loads `app-config.properties`
- `backend/src/main/java/com/companyexpense/repository/*`: JDBC utilities and connection management
- `backend/src/main/java/com/companyexpense/webapp/WEB-INF/*`: `web.xml`, DB config, schema and seed SQL
- `frontend/`: React app (Vite)

---

## Quick start (TL;DR)

```powershell
# 1) Database
mysql -u root -p -e "CREATE DATABASE IF NOT EXISTS company_expense;"
mysql -u root -p company_expense < "backend/src/main/java/com/companyexpense/webapp/WEB-INF/schema.sql"
mysql -u root -p company_expense < "backend/src/main/java/com/companyexpense/webapp/WEB-INF/seed.sql"
# Update backend DB password in app-config.properties

# 2) Backend: deploy to Tomcat (via IDE WAR). Ensure mysql-connector-j is in TOMCAT_HOME/lib.
# Visit http://localhost:8080

# 3) Frontend
cd frontend
npm install
npm run dev
# Visit http://localhost:3000
```

---

## Notes

- This repo intentionally avoids prescriptive build tooling for the backend; feel free to add Maven/Gradle. If you want, I can generate a minimal Maven `pom.xml` to build a WAR quickly.
