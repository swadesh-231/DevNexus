# DevNexus 🚀

An in-development full-stack code generation and project workspace platform. This system is being built as a **monolithic Spring Boot application** to eventually enable users to generate code, manage projects, collaborate, preview applications, and interact with AI.

---

## 📌 Current Status

The project is currently in its early development phase. At present, the foundational data models (**Entity classes**), core repositories, and basic services (User and Authentication) have been implemented. 

### ✅ Completed So Far
* **Entity Layer**: Models for `User`, `Project`, `ChatMessage`, `ChatSession`, `Plan`, `Preview`, `Subscription`, `ProjectFile`, etc.
* **Service & Repository Lines**: Basic user management and authentication (`AuthService`, `UserService`).
* **Monolithic Architecture**: Configured as a single Spring Boot application.

---

## ⚙️ System Architecture

DevNexus is currently structured following a **monolithic** architecture using Spring Boot, prioritizing simplicity and speed of development in its current phase, rather than a full microservices approach.

### Backend Tech Stack
* **Java 17+**
* **Spring Boot**
* **Hibernate / JPA** for Entity mapping

---

## 🚀 Getting Started

### Prerequisites

* Java 17+

### Setup Steps

#### 1. Clone the Repository
```bash
git clone https://github.com/your-username/devnexus.git
cd devnexus
```

#### 2. Backend Setup
```bash
./gradlew build
./gradlew bootRun
```

---

## 📊 Planned Features

The following features and architectural enhancements are planned for future releases as the application grows:

### 🔹 AI Code Generation & RAG
* AI-powered coding assistant with streaming responses.
* Context-aware code generation.
* Vector search (RAG) implementation for codebase indexing and semantic search.

### � Advanced Project & File Management
* Kubernetes-based sandbox execution environments for instant, secure app previews.
* MinIO integration for automatic file storage, project versioning, and retrieval.
* Fetch file trees and download full projects as ZIPs.
* Real-time log streaming and debugging.

### � Platform Expansion
* Stripe integration for Payment & Plans (Free vs Pro).
* Quota management and rate limiting via Redis.
* Chat sessions with full conversation history and memory.
* Potential migration to Microservices once the platform scales.

---

## 📄 License
This project is open-source and available under the MIT License.

---

## 🤝 Contribution
Contributions are welcome. Feel free to fork, improve, and submit pull requests.

---

## 📬 Contact
For questions or collaboration, reach out through GitHub issues or discussions.

---

**Built for scalable, intelligent, and collaborative AI development workflows.**
