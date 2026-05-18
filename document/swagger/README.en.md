# Mini Job Match API Training

## Overview

This repository is a training project for developing Mini Job Match API using TypeSpec.

## Prerequisites

- Node.js 22.14.0
- pnpm 10.13.1
- Docker
- Volta (recommended)

## Project Structure

```
backend-api-training-intern/
├── README.md                # Project description
├── .gitignore              # Git ignore settings
└── document/               # Document directory
    └── swagger/            # Swagger training
        ├── README.md       # Japanese README
        ├── README.en.md    # This file (English)
        ├── package.json    # Root package configuration
        ├── pnpm-workspace.yaml # pnpm workspace configuration
        ├── turbo.json      # Turbo configuration
        ├── user-api/ # Mini JobMatch!/User API
        │   ├── main.tsp
        │   ├── package.json
        │   ├── tspconfig.yaml
        │   ├── docker-compose.yaml
        │   └── tsp-output/
        ├── recruiter-project-api/ # Mini JobMatch!/Recruiter Project API
        │   ├── main.tsp
        │   ├── package.json
        │   ├── tspconfig.yaml
        │   ├── docker-compose.yaml
        │   └── tsp-output/
        └── jobseeker-project-api/ # Mini JobMatch!/Jobseeker Project API
            ├── main.tsp
            ├── package.json
            ├── tspconfig.yaml
            ├── docker-compose.yaml
            └── tsp-output/
```

## Setup

1. **Install dependencies**
   ```bash
   pnpm install
   ```

2. **Set Node.js version**
   ```bash
   volta pin node@22.14.0
   ```

## Development Commands

### Build
```bash
# Build all APIs
volta run --node 22.14.0 pnpm build

# Build specific API
volta run --node 22.14.0 pnpm build:user-api
volta run --node 22.14.0 pnpm build:recruiter-project-api  
volta run --node 22.14.0 pnpm build:jobseeker-project-api
```

### Development Mode (File Watching)
```bash
# Watch all APIs
volta run --node 22.14.0 pnpm watch

# Watch specific API
volta run --node 22.14.0 pnpm watch:user-api
volta run --node 22.14.0 pnpm watch:recruiter-project-api
volta run --node 22.14.0 pnpm watch:jobseeker-project-api
```

### Start All APIs' SwaggerUI & Mock Servers

**Start all three API services:**
```bash
# User API (Port 20001/21001)
cd user-api && docker-compose up -d && cd ..

# Recruiter Project API (Port 20002/21002)  
cd recruiter-project-api && docker-compose up -d && cd ..

# Jobseeker Project API (Port 20003/21003)
cd jobseeker-project-api && docker-compose up -d && cd ..
```

**Start all services in one line:**
```bash
(cd user-api && docker-compose up -d) && (cd recruiter-project-api && docker-compose up -d) && (cd jobseeker-project-api && docker-compose up -d)
```

**Check services:**
```bash
docker ps | grep -E "(swagger-ui|mock-server)"
```

**Stop all services:**
```bash
(cd user-api && docker-compose down) && (cd recruiter-project-api && docker-compose down) && (cd jobseeker-project-api && docker-compose down)
```

## Access URLs

### User API
- **SwaggerUI**: http://localhost:20001
- **Mock Server**: http://localhost:21001

### Recruiter Project API  
- **SwaggerUI**: http://localhost:20002
- **Mock Server**: http://localhost:21002

### Jobseeker Project API
- **SwaggerUI**: http://localhost:20003
- **Mock Server**: http://localhost:21003

## API Testing Examples

```bash
# User API Mock server health check
curl http://localhost:21001/health

# Recruiter Project API Mock server health check
curl http://localhost:21002/health

# Jobseeker Project API Mock server health check
curl http://localhost:21003/health

# Example response (common to all APIs)
{
  "status": "ok",
  "timestamp": "2025-01-31T02:54:05.000Z"
}
```

## Editing TypeSpec Files

1. Edit each API's main.tsp file:
   - `user-api/main.tsp`
   - `recruiter-project-api/main.tsp`  
   - `jobseeker-project-api/main.tsp`
2. Automatically recompiled (when in watch mode)
3. Corresponding SwaggerUI and Mock Server are automatically updated

## Port Configuration

| API | SwaggerUI | Mock Server |
|-----|-----------|-------------|
| User API | 20001 | 21001 |
| Recruiter Project API | 20002 | 21002 |
| Jobseeker Project API | 20003 | 21003 |

## Development Workflow

1. Edit TypeSpec files (`.tsp`)
2. OpenAPI specification is automatically generated via compilation
3. Review specification in SwaggerUI
4. Test API with Mock Server
5. Adjust specification as needed

## Available Scripts

- `pnpm build` - Build all APIs
- `pnpm watch` - Watch and rebuild all APIs
- `pnpm build:user-api` - Build User API only
- `pnpm build:recruiter-project-api` - Build Recruiter Project API only
- `pnpm build:jobseeker-project-api` - Build Jobseeker Project API only
- `pnpm watch:user-api` - Watch User API only
- `pnpm watch:recruiter-project-api` - Watch Recruiter Project API only
- `pnpm watch:jobseeker-project-api` - Watch Jobseeker Project API only
- `pnpm turbo:clean` - Clean Turbo cache
- `pnpm check-env` - Check Node.js and npm versions

## Additional Notes

- All generated OpenAPI specifications are available in `tsp-output/@typespec/openapi3/`
- Docker services use the latest SwaggerUI (v5.21.0) and Stoplight Prism for mocking
- The project uses Volta for Node.js version management
- Turbo is used for efficient monorepo build orchestration