# AI-Powered Software Engineer API

A Spring Boot REST API that serves as an AI toolkit for software engineers. Built with Spring AI and OpenAI integration, it provides intelligent learning path recommendations, interview preparation, and tech stack analysis.

## Features

- **CRUD for Software Engineers** — manage engineer profiles stored in PostgreSQL
- **AI Learning Path Generator** — when a new engineer is added, OpenAI automatically generates a personalized learning roadmap based on their tech stack
- **AI Interview Prep** — generate 5 tailored interview Q&A pairs for any tech stack and experience level
- **AI Tech Stack Comparison** — compare two tech stacks across pros/cons, job market, learning curve, and get a clear verdict
- **Swagger UI** — interactive API documentation browsable at `/swagger-ui.html`
- **Health & Metrics** — production-ready actuator endpoints

## Tech Stack

| Layer      | Technology                       |
| ---------- | -------------------------------- |
| Framework  | Spring Boot 3.4.2                |
| Language   | Java 21                          |
| AI         | Spring AI 1.0.0-M5 + OpenAI      |
| Database   | PostgreSQL                       |
| ORM        | Spring Data JPA / Hibernate      |
| Validation | Bean Validation (Jakarta)        |
| API Docs   | SpringDoc OpenAPI 3 / Swagger UI |
| Monitoring | Spring Boot Actuator             |
| Container  | Docker + Docker Compose          |
| Build      | Maven                            |

## Prerequisites

- Java 21+
- Maven
- Docker & Docker Compose
- An [OpenAI API key](https://platform.openai.com/api-keys)

## Getting Started

**1. Clone the repository**

```bash
git clone <your-repo-url>
cd spring-boot-main
```

**2. Configure environment variables**

```bash
cp .env.example .env
```

Open `.env` and fill in your values:

```env
DB_NAME=amigos
DB_USERNAME=your_db_username
DB_PASSWORD=your_db_password
OPEN_AI_KEY=sk-...
```

**3. Start the database**

```bash
docker-compose up -d
```

**4. Run the application**

```bash
./mvnw spring-boot:run
```

The API will be available at `http://localhost:8080`.

## API Endpoints

### Software Engineers

| Method   | Endpoint                          | Description                                         |
| -------- | --------------------------------- | --------------------------------------------------- |
| `GET`    | `/api/v1/software-engineers`      | Get all engineers                                   |
| `GET`    | `/api/v1/software-engineers/{id}` | Get engineer by ID                                  |
| `POST`   | `/api/v1/software-engineers`      | Add engineer (triggers AI learning path generation) |
| `PUT`    | `/api/v1/software-engineers/{id}` | Update engineer                                     |
| `DELETE` | `/api/v1/software-engineers/{id}` | Delete engineer                                     |

**Example — Add a new engineer:**

```json
POST /api/v1/software-engineers
{
  "name": "Jane Doe",
  "techStack": "Java, Spring Boot, PostgreSQL"
}
```

---

### Interview Prep

| Method | Endpoint                 | Description                    |
| ------ | ------------------------ | ------------------------------ |
| `POST` | `/api/v1/interview-prep` | Generate 5 interview Q&A pairs |

**Example:**

```json
POST /api/v1/interview-prep
{
  "techStack": "Java, Spring Boot",
  "experienceLevel": "mid-level"
}
```

---

### Tech Stack Comparison

| Method | Endpoint                     | Description                      |
| ------ | ---------------------------- | -------------------------------- |
| `POST` | `/api/v1/tech-stack/compare` | Compare two tech stacks using AI |

**Example:**

```json
POST /api/v1/tech-stack/compare
{
  "firstStack": "Spring Boot, Java",
  "secondStack": "Node.js, Express"
}
```

The response includes an AI-generated breakdown covering:

- Overview of each stack
- Pros & cons
- Job market demand and salary ranges
- Learning curve
- A concrete recommendation

---

### Other

| Endpoint                | Description                   |
| ----------------------- | ----------------------------- |
| `GET /swagger-ui.html`  | Interactive API documentation |
| `GET /actuator/health`  | Application health status     |
| `GET /actuator/info`    | Application info              |
| `GET /actuator/metrics` | Application metrics           |

## Environment Variables

| Variable      | Description              |
| ------------- | ------------------------ |
| `DB_NAME`     | PostgreSQL database name |
| `DB_USERNAME` | PostgreSQL username      |
| `DB_PASSWORD` | PostgreSQL password      |
| `OPEN_AI_KEY` | OpenAI API key           |

These are loaded from the `.env` file at startup. See `.env.example` for the template. The `.env` file is gitignored and will never be committed.

## Project Structure

```
src/main/java/com/project/
├── Application.java
├── AiService.java                      # OpenAI ChatClient wrapper
├── SoftwareEngineer.java               # JPA entity
├── SoftwareEngineerController.java
├── SoftwareEngineerRepository.java
├── SoftwareEngineerService.java
│
├── exception/
│   ├── ResourceNotFoundException.java  # 404 exception
│   ├── ErrorResponse.java              # Standardized error response DTO
│   └── GlobalExceptionHandler.java     # @RestControllerAdvice
│
├── interviewprep/
│   ├── InterviewPrepController.java
│   ├── InterviewPrepRequest.java
│   ├── InterviewPrepResponse.java
│   └── InterviewPrepService.java
│
└── techstack/
    ├── TechStackCompareController.java
    ├── TechStackCompareRequest.java
    ├── TechStackCompareResponse.java
    └── TechStackCompareService.java
```
