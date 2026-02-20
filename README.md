# DevNexus 🚀

An AI-powered full-stack code generation and project workspace platform inspired by modern AI development tools. This system enables users to generate code, manage projects, collaborate, preview applications, and interact with AI through real-time streaming.

---

## 📌 Overview

This project is designed to provide a complete AI developer workspace where users can create and manage projects, generate code using LLMs, preview applications instantly, and collaborate with team members.

The architecture includes scalable microservices, AI intelligence services, vector search, and Kubernetes-based execution environments.

The platform integrates an API gateway, intelligence service, vector database, code execution service, and cloud storage to provide real-time AI coding and preview capabilities. 

---

## ✨ Core Features

### 🔹 Project Management
* Create and manage projects
* List and organize projects
* Multi-user collaboration
* Workspace environment per project

### 🔹 Authentication & User Management
* Login and Sign-up
* Secure authentication
* Profile management
* Team and member access control

### 🔹 AI Code Generation
* AI-powered coding assistant
* Context-aware code generation
* Streaming responses
* Retry generation if failure occurs
* Full session and chat history

### 🔹 Chat & Sessions
* Create new AI chat sessions
* Load full chat history
* Real-time streaming chat
* Context memory from past conversations

### 🔹 File Management
* Get file tree with metadata
* Fetch file content
* Download full project as ZIP
* Automatic file storage and versioning

### 🔹 Live Preview & Logs
* Project preview environment
* Real-time log streaming
* Debugging and monitoring

---

## ⚙️ System Architecture

The platform follows a distributed, cloud-native microservices architecture:

### 🧠 Intelligence Layer
* Handles AI prompts
* Maintains chat memory
* Integrates with LLM providers
* Supports tool execution (file access, code generation)

### 🔍 Vector Search (RAG)
* Codebase indexing
* Chunking and embedding
* Semantic similarity search
* Improves contextual AI responses

### 📦 Storage
* Object storage (e.g., MinIO)
* File buffering and indexing
* Versioning and retrieval

### ☁️ Execution Environment
* Kubernetes-based sandbox
* Independent isolated containers
* Secure code execution
* Dynamic preview generation

User prompts pass through the API gateway, reach the intelligence service, interact with LLMs, and generate files which are stored and executed in sandbox environments.

---

## 💳 Additional Features

### 🔸 Payment & Plans
* Stripe integration
* FREE and PRO plans
* Token usage tracking
* Preview environment quotas

### 🔸 Quota Management
* Token usage monitoring
* Running preview limits
* Usage analytics

### 🔸 Rate Limiting
* Redis-based throttling
* API protection

### 🔸 Observability
* Distributed tracing with Zipkin
* Monitoring and debugging

---

## 👥 Collaboration

* One project can have multiple users
* Team-based access control
* Shared workspaces

---

## 🛠️ Tech Stack

### Backend
* Spring Boot
* Microservices architecture
* Spring Cloud API Gateway
* Redis
* Stripe
* Kubernetes

### AI & Data
* LLM integrations
* RAG pipelines
* Vector database (e.g., Qdrant)

### Storage
* MinIO
* File and project storage

### DevOps
* Docker
* Kubernetes
* Observability tools

### Frontend
* React / Next.js
* Modern UI
* Real-time streaming

---

## 🚀 Getting Started

### Prerequisites

* Java 17+
* Node.js
* Docker
* Kubernetes
* Redis
* MinIO

### Setup Steps

#### 1. Clone the Repository
```bash
git clone https://github.com/your-username/devnexus.git
cd devnexus
```

#### 2. Backend Setup
```bash
cd backend
./gradlew build
./gradlew bootRun
```

#### 3. Frontend Setup
```bash
cd frontend
npm install
npm run dev
```

#### 4. Infrastructure
* Start Redis
* Start MinIO
* Configure Kubernetes
* Setup vector database

---

## 🔐 Security
* Secure authentication
* Role-based access
* Isolated execution environments
* Rate limiting
* Monitoring and logging

---

## 📊 Future Improvements
* Advanced collaboration
* Git integration
* Plugin ecosystem
* Model selection
* Fine-tuning
* Offline support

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
