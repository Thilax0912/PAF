# Development Guide

## Quick Start

### Prerequisites
- Java 17+
- Node.js 16+
- Maven 3.6+
- Docker & Docker Compose (optional)

### Option 1: Local Development

#### Backend
```bash
cd backend
mvn spring-boot:run
```

#### Frontend
```bash
cd frontend
npm install
npm start
```

### Option 2: Docker Development

#### Using Docker Compose
```bash
# Start all services
docker-compose up -d

# View logs
docker-compose logs -f

# Stop services
docker-compose down
```

#### Individual Services
```bash
# Database only
docker-compose up h2-database

# Backend only
docker-compose up backend

# Frontend only
docker-compose up frontend
```

## Environment Configuration

### Backend Environment Variables
Create `.env` file in backend directory:
```env
GOOGLE_CLIENT_ID=your-google-client-id
GOOGLE_CLIENT_SECRET=your-google-client-secret
JWT_SECRET=your-super-secret-jwt-key
JWT_EXPIRATION=86400000
FRONTEND_URL=http://localhost:3000
```

### Frontend Environment Variables
```env
REACT_APP_API_URL=http://localhost:8080/api
REACT_APP_WS_URL=ws://localhost:8080/api/ws
```

## Database Setup

### H2 Console Access
- **URL**: http://localhost:8080/api/h2-console
- **JDBC URL**: `jdbc:h2:mem:smart_campus`
- **Username**: sa
- **Password**: (empty)

### Production Database (MySQL)
Update `application.yml`:
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/smart_campus
    username: your-username
    password: your-password
    driver-class-name: com.mysql.cj.jdbc.Driver
```

## Testing

### Mock Login Users
- **Admin**: admin@campus.edu (Full access)
- **User**: user@campus.edu (Basic access)
- **Technician**: tech@campus.edu (Ticket management)

### API Testing
```bash
# Test mock login
curl -X POST http://localhost:8080/api/mock/login \
  -H "Content-Type: application/json" \
  -d '{"email":"admin@campus.edu","name":"Admin User","role":"ADMIN"}'

# Test protected endpoint (requires JWT)
curl -X GET http://localhost:8080/api/user/profile \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

## Debugging

### Backend Debugging
Add to `application.yml`:
```yaml
logging:
  level:
    com.campus: DEBUG
    org.springframework.security: DEBUG
```

### Frontend Debugging
```bash
# Enable React DevTools
npm start

# Chrome DevTools
F12 -> Network tab -> XHR/Fetch requests
```

## Common Issues

### CORS Issues
Ensure frontend URL is in CORS configuration:
```java
// SecurityConfig.java
.allowedOrigins("http://localhost:3000")
```

### JWT Issues
Check JWT secret and expiration:
```yaml
# application.yml
jwt:
  secret: your-secret-key
  expiration: 86400000
```

### Database Issues
Clear H2 database:
```bash
# Delete .db files in project root
rm -f *.db
```

## Performance Monitoring

### Backend Metrics
- **Actuator**: http://localhost:8080/api/actuator
- **Health**: http://localhost:8080/api/actuator/health
- **Metrics**: http://localhost:8080/api/actuator/metrics

### Frontend Performance
- **React DevTools**: Component updates
- **Network Tab**: API response times
- **Console**: WebSocket connection status
