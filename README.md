# Mini Job Match API Training

[![Java](https://img.shields.io/badge/Java-21-orange.svg)](https://openjdk.java.net/projects/jdk/21/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.4.5-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Node.js](https://img.shields.io/badge/Node.js-22.14.0-green.svg)](https://nodejs.org/)
[![TypeSpec](https://img.shields.io/badge/TypeSpec-Latest-blue.svg)](https://typespec.io/)

[日本語](./document/swagger/README.md) | [English](./document/swagger/README.en.md)

---

## 🎯 Overview

This is a **comprehensive training project** combining enterprise-level Java Spring Boot API development with modern API specification design using TypeSpec. The project demonstrates:

- **Backend API Development** with Spring Boot, jOOQ, and MySQL
- **API-First Design** using TypeSpec for OpenAPI specification
- **Enterprise Patterns** including dual datasource configuration and advanced logging
- **Modern Development Tooling** with Docker, pnpm workspaces, and Turbo

## 🏗️ Architecture

### Hybrid Architecture
```
┌─────────────────────┐    ┌─────────────────────┐
│   Java Backend      │    │   TypeSpec APIs     │
│   (Spring Boot)     │    │   (Documentation)   │
├─────────────────────┤    ├─────────────────────┤
│ • REST APIs         │    │ • OpenAPI 3.0       │
│ • Database Layer    │    │ • Mock Servers      │
│ • Business Logic    │    │ • SwaggerUI         │
│ • Data Validation   │    │ • Interactive Docs  │
└─────────────────────┘    └─────────────────────┘
```

## 📁 Project Structure

```
backend-api-training-intern/
├── README.md                           # This file
├── pom.xml                            # Root Maven configuration
├── package.json                       # Node.js dependencies (TypeSpec)
│
├── apps/                              # Java applications
│   └── minijobmatch-user-data-api/      # Main Spring Boot application
│       ├── src/main/java/             # Java source code
│       ├── src/main/resources/        # Configuration files
│       ├── pom.xml                    # Application dependencies
│       └── target/                    # Build artifacts
│
├── packages/                          # Shared Java modules
│   ├── domain/                        # Domain models
│   ├── exception/                     # Exception handling
│   ├── infrastructure/                # Infrastructure components
│   └── pom.xml                        # Packages configuration
│
└── document/swagger/                  # API documentation
    ├── user-api/                      # User API specification
    ├── recruiter-project-api/         # Recruiter API specification
    ├── jobseeker-project-api/        # Jobseeker API specification
    ├── package.json                   # TypeSpec dependencies
    └── turbo.json                     # Build configuration
```

## 🚀 Technology Stack

### Backend (Java)
- **Framework**: Spring Boot 3.4.5
- **Java Version**: 21 (LTS)
- **Database**: MySQL with jOOQ
- **Connection Pool**: HikariCP
- **Build Tool**: Maven 3.x
- **Architecture**: Multi-module Maven project

### API Documentation (Node.js)
- **Specification**: TypeSpec
- **Runtime**: Node.js 22.14.0 (LTS)
- **Package Manager**: pnpm 10.13.1
- **Build System**: Turbo (monorepo)
- **Mock Server**: Stoplight Prism
- **Documentation**: SwaggerUI 5.21.0

### Development Tools
- **Version Control**: Git
- **Containerization**: Docker & Docker Compose
- **Node Version Manager**: Volta (recommended)
- **Code Quality**: SpotBugs, Google Java Style

## 🛠️ Prerequisites

### Required
- **Java 21** or higher
- **Maven 3.6** or higher
- **Node.js 22.14.0** (use Volta for version management)
- **pnpm 10.13.1**
- **Docker & Docker Compose**
- **MySQL 8.0** or higher

### Recommended
- **Volta** for Node.js version management
- **IDE**: IntelliJ IDEA or VS Code with Java extensions

## ⚡ Quick Start

### 1. Clone and Setup
```bash
# Clone the repository
git clone <repository-url>
cd backend-api-training-intern

# Install Node.js dependencies for TypeSpec
cd document/swagger
pnpm install

# Set Node.js version (if using Volta)
volta pin node@22.14.0
```

### 2. Build Java Application
```bash
# From project root
./mvnw clean compile

# Or build specific modules
cd apps/minijobmatch-user-data-api
./mvnw clean compile

# Generate jooq java class
./mvnw generate-sources -P generate-jooq -pl packages/infrastructure
```

### 3. Start TypeSpec Development Environment
```bash
cd document/swagger

# Build all API specifications
pnpm build

# Start development mode (file watching)
pnpm watch

# Start Docker services (SwaggerUI + Mock Servers)
pnpm run start:all
```

## 🌐 Service Endpoints

### API Documentation & Mock Servers

| Service | SwaggerUI | Mock Server | Status |
|---------|-----------|-------------|---------|
| **User API** | [http://localhost:20001](http://localhost:20001) | [http://localhost:21001](http://localhost:21001) | ✅ Active |
| **Recruiter Project API** | [http://localhost:20002](http://localhost:20002) | [http://localhost:21002](http://localhost:21002) | ✅ Active |
| **Jobseeker Project API** | [http://localhost:20003](http://localhost:20003) | [http://localhost:21003](http://localhost:21003) | ✅ Active |

### Java Application

| Application | Port | Health Check | Metrics |
|-------------|------|--------------|---------|
| **Recruiter Project API** | [http://localhost:5000](http://localhost:5000) | [http://localhost:5000/actuator/health](http://localhost:5000/actuator/health) | [http://localhost:5000/actuator/metrics](http://localhost:5000/actuator/metrics) |
| **Jobseeker Project API** | [http://localhost:5001](http://localhost:5001) | [http://localhost:5001/actuator/health](http://localhost:5001/actuator/health) | [http://localhost:5001/actuator/metrics](http://localhost:5001/actuator/metrics) |
| **User API** | [http://localhost:5002](http://localhost:5002) | [http://localhost:5002/actuator/health](http://localhost:5002/actuator/health) | [http://localhost:5002/actuator/metrics](http://localhost:5002/actuator/metrics) |

## 🚀 Running Java Applications

### 1. Recruiter Project API (Port 5000)

The Recruiter Project API handles project management functionality for recruiters.

```bash

# Compile the application
mvn clean compile

# Navigate to the application directory
cd apps/recruiter-project-api

# Run the application
mvn spring-boot:run

# Test the application
curl http://localhost:5000/actuator/metrics
```

### 2. Jobseeker Project API (Port 5001)

The Jobseeker Project API manages projects and campaigns for jobseekers.

```bash
# Compile the application
mvn clean compile

# Navigate to the application directory
cd apps/jobseeker-project-api

# Run the application
mvn spring-boot:run

# Test the application
curl http://localhost:5001/actuator/metrics
```

### 3. User API (Port 5002)

The User API handles user management and authentication functionality.

```bash
# Compile the application
mvn clean compile

# Navigate to the application directory
cd apps/user-api

# Run the application
mvn spring-boot:run

# Test the application
curl http://localhost:5002/actuator/metrics
```

## 🧪 Testing APIs

### Health Check Examples
```bash
# Test all mock servers
curl http://localhost:21001/health  # User API
curl http://localhost:21002/health  # Recruiter Project API  
curl http://localhost:21003/health  # Jobseeker Project API

# Expected response (all APIs)
{
  "status": "ok",
  "timestamp": "2025-01-31T02:54:05.000Z"
}
```

### Java Application Testing
```bash
# Start the Spring Boot application
cd apps/minijobmatch-user-data-api
mvn spring-boot:run

# Test health endpoint
curl http://localhost:5000/actuator/health
```

## 🔧 Development Commands

### TypeSpec API Development
```bash
cd document/swagger

# Build all APIs
pnpm build

# Watch mode (auto-rebuild on changes)
pnpm watch

# Build specific API
pnpm build:user-api
pnpm build:recruiter-project-api
pnpm build:jobseeker-project-api

# Clean build cache
pnpm turbo:clean
```

### Java Development
```bash
# From project root
mvn clean compile                    # Compile all modules
mvn clean test                       # Run tests
mvn clean package                    # Package applications
mvn spring-boot:run                  # Run application (from app directory)

# Code quality checks
mvn formatter:format
```

### Docker Services Management
```bash
cd document/swagger

# Start all services
(cd user-api && docker-compose up -d) && \
(cd recruiter-project-api && docker-compose up -d) && \
(cd jobseeker-project-api && docker-compose up -d)

# Check running services
docker ps | grep -E "(swagger-ui|mock-server)"

# Stop all services  
(cd user-api && docker-compose down) && \
(cd recruiter-project-api && docker-compose down) && \
(cd jobseeker-project-api && docker-compose down)
```

## 💡 Key Features

### Java Backend Features
- **🔄 Dual Database Configuration**: Separate reader/writer datasources for scalability
- **📊 Advanced Logging**: Custom jOOQ execution listener with structured logging
- **⚡ Performance Monitoring**: Query execution time tracking and slow query detection
- **🏗️ Clean Architecture**: Layered approach with domain, infrastructure, and application layers
- **🔧 Enterprise Configuration**: HikariCP connection pooling with optimized settings

### TypeSpec API Features  
- **📝 Three Distinct APIs**: User, Recruiter Project, and Jobseeker Project APIs
- **🚀 Live Mock Servers**: Interactive testing environment with real HTTP responses
- **🔄 Hot Reload**: Automatic recompilation and server restart on file changes
- **📋 Interactive Documentation**: SwaggerUI with try-it-out functionality
- **🐳 Docker Integration**: Containerized development environment

## 🎓 Learning Objectives

This project is designed for training in:

1. **🔨 Enterprise Java Development**
   - Spring Boot application architecture
   - Database integration with jOOQ
   - Multi-module Maven projects
   - Configuration management

2. **📖 API-First Design**
   - TypeSpec specification language
   - OpenAPI 3.0 standards
   - Mock-driven development
   - Documentation as code

3. **🛠️ Modern Development Practices**
   - Monorepo management with workspaces
   - Containerization with Docker
   - Build optimization with Turbo
   - Version management with Volta

4. **🏛️ Enterprise Patterns**
   - Dual datasource configuration
   - Connection pooling optimization
   - Structured logging and monitoring
   - Error handling and validation

## 📚 Documentation

- **[TypeSpec Documentation](./document/swagger/README.md)** - Detailed guide for API specification development
- **[English Documentation](./document/swagger/README.en.md)** - English version of TypeSpec guide
- **[Java Source Code](./apps/minijobmatch-user-data-api/src/main/java/)** - Explore the Spring Boot application structure

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)  
5. Open a Pull Request

## 📄 License

This project is for training purposes. Please check with your organization for specific license requirements.

## 🆘 Support

If you encounter any issues:

1. Check the [existing documentation](./document/swagger/)
2. Verify all prerequisites are installed
3. Ensure Docker services are running
4. Check application logs for specific error messages

---

**Happy Learning! 🚀**
