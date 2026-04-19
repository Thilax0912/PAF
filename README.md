# Smart Campus Operations Hub

## Module E: Authentication, Notifications & Security

A comprehensive authentication and security module for Smart Campus Operations Hub with real-time notifications.

## Features

### 🔐 Authentication System
- **OAuth2 Integration**: Google Sign-In support
- **JWT Authentication**: Secure token-based authentication
- **Mock Login**: Testing environment with multiple user roles
- **Role-Based Access**: USER, ADMIN, TECHNICIAN roles

### 📬 Notification System
- **Real-time Notifications**: WebSocket-based live updates
- **Notification Types**: Booking, Ticket, Comment notifications
- **User Preferences**: Customizable notification settings
- **Unread Count**: Real-time unread notification tracking

### 🛡️ Security Features
- **Spring Security**: Comprehensive security configuration
- **CORS Support**: Cross-origin resource sharing
- **JWT Validation**: Secure token validation
- **Global Exception Handling**: Centralized error management

## Technology Stack



### Backend
- **Spring Boot 3.2.0**: Java framework
- **Spring Security**: Authentication & authorization
- **Spring WebSocket**: Real-time communication
- **H2 Database**: In-memory database for development
- **JWT**: JSON Web Tokens for authentication

### Frontend
- **React 18**: Modern JavaScript framework
- **React Router**: Client-side routing
- **TailwindCSS**: Utility-first CSS framework
- **Axios**: HTTP client for API calls
- **WebSocket Client**: Real-time updates

## Project Structure

```
PAF/
├── backend/
│   ├── src/main/java/com/campus/
│   │   ├── config/          # Security & WebSocket config
│   │   ├── controller/       # REST API controllers
│   │   ├── dto/            # Data transfer objects
│   │   ├── model/          # Entity models
│   │   ├── repository/      # Data access layer
│   │   ├── security/        # Security components
│   │   └── service/         # Business logic
│   └── src/main/resources/
│       └── application.yml    # Configuration
├── frontend/
│   ├── src/
│   │   ├── components/     # React components
│   │   ├── contexts/       # React contexts
│   │   ├── pages/          # Page components
│   │   └── services/       # API services
│   └── public/            # Static assets
└── README.md
```

## Getting Started

### Prerequisites
- Java 17+
- Node.js 16+
- Maven 3.6+
- Git

### Backend Setup
```bash
cd backend
mvn spring-boot:run
```

### Frontend Setup
```bash
cd frontend
npm install
npm start
```

### Access Points
- **Frontend**: http://localhost:3000
- **Backend API**: http://localhost:8080/api
- **H2 Console**: http://localhost:8080/api/h2-console

## Authentication

### Google OAuth2 Setup
1. Create Google OAuth2 credentials at [Google Cloud Console](https://console.cloud.google.com/)
2. Add redirect URIs:
   - `http://localhost:8080/api/oauth2/callback/google`
   - `http://localhost:3000/auth/callback`
3. Configure environment variables in `.env` file

### Mock Login
For testing without Google OAuth2, use the mock login system:
- **Admin User**: Full system access
- **Regular User**: Basic user access
- **Technician User**: Ticket management access

## API Endpoints

### Authentication
- `POST /api/oauth2/authorization/google` - Google OAuth2
- `POST /api/mock/login` - Mock authentication
- `POST /api/auth/refresh` - JWT refresh

### Users
- `GET /api/user/profile` - User profile
- `PUT /api/user/notifications` - Update preferences
- `GET /api/user/notifications` - Get notifications

### Admin
- `GET /api/admin/users` - List all users
- `PUT /api/admin/users/{id}/role` - Update user role
- `POST /api/admin/notifications/create` - Create notification

## Security Configuration

### JWT Configuration
- **Secret**: Configurable via environment variables
- **Expiration**: Customizable token lifetime
- **Validation**: Secure token validation

### CORS Configuration
- **Allowed Origins**: Frontend URL
- **Allowed Methods**: GET, POST, PUT, DELETE
- **Allowed Headers**: Authorization, Content-Type

## Development

### Database
- **H2 In-Memory**: For development/testing
- **MySQL Support**: Production-ready configuration
- **JPA/Hibernate**: ORM with automatic schema generation

### WebSocket
- **STOMP Protocol**: Message-oriented communication
- **Topic-based**: User-specific notification channels
- **Real-time Updates**: Instant notification delivery

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## License

This project is licensed under the MIT License.
