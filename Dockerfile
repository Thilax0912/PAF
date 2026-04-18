# Multi-stage build for Smart Campus Hub
FROM node:18-alpine AS frontend-build

WORKDIR /app/frontend
COPY frontend/package*.json ./
RUN npm ci --only=production
COPY frontend/ ./
RUN npm run build

# Backend stage
FROM openjdk:17-jdk-slim AS backend-build

WORKDIR /app/backend
COPY backend/pom.xml ./
COPY backend/src ./src
RUN ./mvnw package -DskipTests

# Final stage
FROM openjdk:17-jre-slim

WORKDIR /app
COPY --from=frontend-build /app/frontend/build ./frontend/build
COPY --from=backend-build /app/backend/target/*.jar ./backend/

EXPOSE 8080

CMD ["java", "-jar", "./backend/smart-campus-hub-1.0.0.jar"]
