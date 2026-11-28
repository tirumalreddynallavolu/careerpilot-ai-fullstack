# CareerPilot AI
A local, single-user career management MVP with Java 21, Spring Boot, React, TypeScript, PostgreSQL and OpenAI API integration.

## Prerequisites
JDK 21, Maven 3.9+, Node.js 20+, Docker Desktop. An OpenAI API key with API billing is needed for AI features (separate from ChatGPT subscription).

## Run locally (Windows PowerShell)
1. From the project root: `docker compose up -d`
2. Open a terminal in `backend` and run:
   ```powershell
   $env:OPENAI_API_KEY="your-api-key"
   $env:OPENAI_MODEL="gpt-4.1-mini"
   mvn spring-boot:run
   ```
3. Open another terminal in `frontend`:
   ```powershell
   npm install
   npm run dev
   ```
4. Open http://localhost:5173. On macOS/Linux use `export OPENAI_API_KEY=...` instead.

The job tracker works without an API key. Never put the API key in frontend code or commit it. Choose an API model available to your account. AI calls may incur charges. Resume text is transmitted to the AI provider; redact personal information.

## Features
- Persistent application CRUD with status filtering and dashboard counts.
- Paste resume text or upload a plain-text file; select a saved job description.
- AI resume comparison, interview questions, feedback, learning roadmap, and career chat (single request, no conversation persistence).
- REST API: GET/POST /api/jobs, PUT/DELETE /api/jobs/{id}, POST /api/ai.

## Smoke test
Create an application, edit its status, refresh the browser to verify persistence, filter it, and delete it. With an API key, paste a sample resume and job description, select analysis, and generate a response. Run `mvn test` in backend and `npm run build` in frontend to check compilation after installing dependencies.

## Scope and next steps
This is a local MVP, not the entire advanced roadmap. Authentication/JWT, per-user authorization, PDF/DOCX parsing, RAG/pgvector, tool-calling agents, notifications, cloud deployment and comprehensive tests are not implemented. Do not expose this application to the public internet until authentication, authorization, request limits, secret handling and production deployment safeguards are implemented. AI match scores are estimates, not actual ATS scores. The project uses direct REST calls to OpenAI rather than Spring AI to simplify setup. Dependencies and live API calls have not been verified in the generation environment.
