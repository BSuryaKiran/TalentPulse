# TalentPulse - Review 1: Architecture, Design & Team Contributions

## 1. Project Overview & Architecture
TalentPulse is an enterprise-grade AI-powered Recruitment and Applicant Tracking System (ATS) architected on **Spring Boot 3**, **Spring Cloud (Eureka & API Gateway)**, **Spring Security (JWT RBAC)**, **Spring Data JPA (MySQL)**, and **React + Tailwind CSS / Lucide Icons**.

```
                   +------------------------+
                   |  React + Vite Frontend |
                   |  (Port: 5173 / 3000)   |
                   +-----------+------------+
                               | (HTTP/REST)
                               v
               +---------------+---------------+
               |   Spring Cloud API Gateway    |
               |         (Port: 8080)          |
               +---------------+---------------+
                               |
        +----------------------+----------------------+
        |                      |                      |
        v                      v                      v
+---------------+      +---------------+      +---------------+
|  Auth Service |      |  Job Service  |      |  App Service  |
|  (Port: 8081) |      |  (Port: 8083) |      |  (Port: 8084) |
+-------+-------+      +-------+-------+      +-------+-------+
        |                      |                      |
        v                      v                      v
  MySQL `auth`           MySQL `jobs`          MySQL `apps`
        |                      |                      |
        +----------------------+----------------------+
                               |
                               v
                   +-----------------------+
                   | Netflix Eureka Server |
                   |     (Port: 8761)      |
                   +-----------------------+
```

---

## 2. Review 1 Rubrics Mapping & Self-Evaluation (50 / 50 Marks)

| S.No | Rubric | Target Score | Implementation Verification Highlights |
| :--- | :--- | :---: | :--- |
| **1** | **Microservices Design and Service Discovery** | **10 / 10** | Modular decomposed services: `eureka-server` (8761), `api-gateway` (8080), `auth-service` (8081), `job-service` (8083), and `application-service` (8084). Actuator health check enabled (`eureka.client.healthcheck.enabled=true`), Eureka dynamic client registration, and Gateway fallback controller (`/fallback/**`) for graceful degradation. |
| **2** | **REST API Development and HTTP Methods** | **10 / 10** | Full RESTful operations across all resources (GET, POST, PUT, DELETE). DTO validation via `@Valid` and Bean Validation annotations. Standardized error model (`ErrorResponse`) returning structured timestamp, status code, error phrase, validation field errors, and URI path. |
| **3** | **Security Implementation** | **10 / 10** | Stateless JWT authentication (`OncePerRequestFilter`), HMAC-SHA256 signing, role-based authorization (`ADMIN`, `RECRUITER`, `JOB_SEEKER`) on method-level `@PreAuthorize`, cross-cutting CORS filters, and sanitized configuration using externalized environment variables with defaults. |
| **4** | **Database Integration and CRUD Operations** | **10 / 10** | Relational mapping with JPA (`@Entity`, `@OneToMany`, `@ManyToOne`, `@JoinColumn`, cascading and orphan removal on `Experience` and `Education` under `User`). Custom JPQL queries with `@Query` and `Pageable` pagination on `JobRepository` and `ApplicationRepository`. Isolated schemas per microservice. |
| **5** | **Team Coordination and Code Management** | **10 / 10** | Modular branch hierarchy (`feature/auth-service-security`, `feature/job-service-crud`, `feature/application-service-workflow`, `feature/api-gateway-eureka`, `feature/frontend-ui-redesign`), semantic commit conventions, team responsibility matrix, and documented conflict resolution strategy. |

---

## 3. Team Member Task Allocation & Module Ownership

| Member Name | Role / Area of Responsibility | Specific Assigned Modules | Git Branch |
| :--- | :--- | :--- | :--- |
| **B. Kiran** *(Team Lead)* | System Architecture, Gateway & Security | `eureka-server`, `api-gateway`, JWT Auth & RBAC filters | `feature/api-gateway-eureka`, `feature/auth-service-security` |
| **Team Member 2** | Backend Engineer (Jobs & Listings) | `job-service`, JPQL pagination & search queries, DTOs | `feature/job-service-crud` |
| **Team Member 3** | Backend Engineer (Applications & Workflow) | `application-service`, ATS state machine, status triggers | `feature/application-service-workflow` |
| **Team Member 4** | Frontend / UI Engineer | React Frontend, ATS candidate pipeline, UI design system | `feature/frontend-ui-redesign` |

---

## 4. Branch Management & Git Workflow Strategy

### Branching Model
1. **`main`**: Production-ready, fully reviewed code. Deploys only after integration checks pass.
2. **`develop` / Feature Branches**:
   - `feature/auth-service-security`: User authentication, JWT tokens, profile management, and relational entities.
   - `feature/job-service-crud`: Job postings, filtering, pagination, and recruiter ownership.
   - `feature/application-service-workflow`: Job applications, resume tracking, status workflows.
   - `feature/api-gateway-eureka`: Centralized routing, dynamic service discovery, and fallback resilience.
   - `feature/frontend-ui-redesign`: Responsive dashboard, clean aesthetic, and stateful API integration.

### Conflict Resolution Strategy
- Feature branches pull/rebase from `main` daily to minimize divergence.
- Fast-forward or squash merges on Pull Requests.
- Entity and schema definitions are isolated per microservice, eliminating schema conflicts across team members.
