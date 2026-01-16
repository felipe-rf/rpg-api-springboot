# RPG Character API - Docker Setup Guide

## 🐳 Running with Docker Compose

### Prerequisites
- Docker installed and running
- Docker Compose installed

### Quick Start

Start all services (PostgreSQL, API, and pgAdmin):

```bash
docker-compose up --build
```

This will:
1. Build the Spring Boot API Docker image
2. Start PostgreSQL database
3. Start the API application (with automatic database seeding)
4. Start pgAdmin for database management

### Individual Service Control

**Start services in detached mode:**
```bash
docker-compose up -d --build
```

**Stop all services:**
```bash
docker-compose down
```

**Stop and remove volumes (full reset):**
```bash
docker-compose down -v
```

**View logs:**
```bash
# All services
docker-compose logs -f

# API only
docker-compose logs -f api

# PostgreSQL only
docker-compose logs -f postgres
```

**Rebuild API after code changes:**
```bash
docker-compose up -d --build api
```

## 📦 Services

### 1. PostgreSQL Database
- **Container:** `dnd-postgres`
- **Port:** `5432`
- **Database:** `dnd_db`
- **Username:** `dnd_user`
- **Password:** `dnd_password`

### 2. RPG API (Spring Boot)
- **Container:** `dnd-api`
- **Port:** `8080`
- **Health Check:** `http://localhost:8080/actuator/health`
- **Base URL:** `http://localhost:8080/api`

#### Endpoints:
- `GET /api/characters` - List all characters
- `GET /api/characters/{id}` - Get character by ID
- `POST /api/characters` - Create new character
- `PUT /api/characters/{id}` - Update character
- `DELETE /api/characters/{id}` - Delete character
- `GET /api/spells` - List all spells
- `GET /api/spells/{id}` - Get spell by ID
- `POST /api/spells` - Create new spell
- `PUT /api/spells/{id}` - Update spell
- `DELETE /api/spells/{id}` - Delete spell

### 3. pgAdmin
- **Container:** `dnd-pgadmin`
- **Port:** `5050`
- **URL:** `http://localhost:5050`
- **Email:** `admin@dnd.com`
- **Password:** `admin`

## 🧪 Testing the API

Once running, test the API:

```bash
# Check health
curl http://localhost:8080/actuator/health

# Get all characters
curl http://localhost:8080/api/characters

# Get a specific character
curl http://localhost:8080/api/characters/1

# Get all spells
curl http://localhost:8080/api/spells

# Create a new character
curl -X POST http://localhost:8080/api/characters \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Aragorn",
    "race": "Human",
    "characterClass": "Ranger",
    "level": 10,
    "strength": 16,
    "dexterity": 14,
    "constitution": 15,
    "intelligence": 12,
    "wisdom": 14,
    "charisma": 13,
    "hp": 85
  }'
```

## 🔄 Database Seeding

The API automatically seeds the database with sample data on first run:
- 6 sample characters (Gandalf, Merlin, Elara, Thorin, Lyra, Shadowblade)
- 8 sample spells (Fireball, Magic Missile, Healing Word, etc.)

To reset and re-seed:
```bash
docker-compose down -v
docker-compose up --build
```

## 🛠️ Development Workflow

### Making Code Changes

1. Edit your Java code
2. Rebuild and restart the API:
   ```bash
   docker-compose up -d --build api
   ```

### Running Tests Before Building

```bash
./mvnw clean test
```

### Running Locally (without Docker)

If you prefer to run locally but use Docker for PostgreSQL:

```bash
# Start only PostgreSQL
docker-compose up -d postgres

# Run the API locally
./mvnw spring-boot:run
```

## 📊 Monitoring

### Health Checks

The API includes health check endpoints:

```bash
# Basic health
curl http://localhost:8080/actuator/health

# Detailed info (if configured)
curl http://localhost:8080/actuator/info
```

### Container Health

Check container status:
```bash
docker-compose ps
```

Expected output:
```
NAME          IMAGE              STATUS           PORTS
dnd-api       rpg-api:latest     Up (healthy)     0.0.0.0:8080->8080/tcp
dnd-pgadmin   dpage/pgadmin4     Up               0.0.0.0:5050->80/tcp
dnd-postgres  postgres:16-alpine Up (healthy)     0.0.0.0:5432->5432/tcp
```

## 🐛 Troubleshooting

### API won't start
1. Check PostgreSQL is healthy: `docker-compose logs postgres`
2. Check API logs: `docker-compose logs api`
3. Ensure port 8080 is not in use: `lsof -i :8080`

### Database connection issues
1. Verify PostgreSQL is running: `docker-compose ps postgres`
2. Check connection: `docker-compose exec postgres pg_isready -U dnd_user`
3. Reset database: `docker-compose down -v && docker-compose up -d`

### Build errors
1. Clean Maven cache: `./mvnw clean`
2. Remove Docker images: `docker-compose down --rmi all`
3. Rebuild: `docker-compose up --build`

### Port conflicts
If ports are already in use, modify docker-compose.yml:
```yaml
ports:
  - "8081:8080"  # Change host port
```

## 📁 Files

- **Dockerfile** - Multi-stage build for the API
- **.dockerignore** - Files to exclude from Docker build
- **docker-compose.yml** - Service orchestration
- **src/main/java/.../config/DataSeeder.java** - Database seeder

## 🚀 Production Considerations

For production deployment:

1. **Use environment variables** for sensitive data
2. **Change default passwords** in docker-compose.yml
3. **Use proper secrets management** (Docker secrets, vault, etc.)
4. **Enable HTTPS** with a reverse proxy (nginx, traefik)
5. **Set resource limits** in docker-compose.yml:
   ```yaml
   deploy:
     resources:
       limits:
         cpus: '0.5'
         memory: 512M
   ```
6. **Use production-ready logging** and monitoring
7. **Change `ddl-auto` to `validate`** or `none` in production

## 📚 Additional Resources

- [Docker Documentation](https://docs.docker.com/)
- [Docker Compose Documentation](https://docs.docker.com/compose/)
- [Spring Boot Docker Guide](https://spring.io/guides/topicals/spring-boot-docker/)
