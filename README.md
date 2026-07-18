# CareerConnectAI

CareerConnectAI is a Spring Boot based Placement Management System integrated with Ollama AI. It helps manage students, companies, placement drives, job applications, and provides AI-powered career guidance.

---

## Features

- Student Management
- Company Management
- Placement Drive Management
- Job Application Management
- Eligibility Checking using Strategy Pattern
- AI Career Assistant using Ollama
- Global Exception Handling
- Input Validation using Jakarta Validation

---

## Technologies Used

- Java 17
- Spring Boot
- Maven
- Lombok
- REST API
- Ollama
- Postman

---

## Design Patterns Used

### Strategy Pattern
Used to evaluate student eligibility for placement drives.

### Adapter Pattern
Used to connect the application with Ollama AI.

---

## API Endpoints

### Students

POST /students

GET /students/{id}

GET /students

DELETE /students/{id}

---

### Companies

POST /companies

GET /companies

DELETE /companies/{id}

---

### Placement Drives

POST /drives

GET /drives

DELETE /drives/{id}

---

### Applications

POST /applications

PATCH /applications/{id}/status

GET /applications

---

### AI Assistant

POST /api/chat

---

## AI Integration

The application communicates with a locally running Ollama server using the Adapter Pattern.

Model Used:

llama3.2:3b

---

## Author
Shubham Kumar

B.Tech AIML C