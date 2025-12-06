# 🚗 Uber Rideshare Backend API

A complete RESTful API backend for a rideshare application built with Spring Boot and MongoDB.

## 🚀 Features

- **User Authentication**: JWT-based authentication with secure password hashing
- **Role-Based Access Control**: Separate permissions for Users and Drivers
- **Ride Management**: Complete ride lifecycle (Request → Accept → Complete)
- **MongoDB Integration**: NoSQL database for flexible data storage
- **Input Validation**: Comprehensive request validation
- **Error Handling**: Centralized exception handling with user-friendly messages

## 🛠️ Tech Stack

- **Spring Boot 3.2.0**
- **MongoDB** (NoSQL Database)
- **Spring Security** with JWT
- **Maven** (Build Tool)
- **Java 17**

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.6+
- MongoDB (running on localhost:27017)

## 🔧 Installation & Setup

### 1. Clone the repository
```bash
git clone https://github.com/YOUR_USERNAME/uber-rideshare-backend.git
cd uber-rideshare-backend
```

### 2. Install and Start MongoDB

**macOS (using Homebrew):**
```bash
brew tap mongodb/brew
brew install mongodb-community
brew services start mongodb/brew/mongodb-community
```

**Or using Docker:**
```bash
docker run -d -p 27017:27017 --name mongodb mongo:latest
```

### 3. Configure Application

Update `src/main/resources/application.yaml` if needed:
```yaml
spring:
  data:
    mongodb:
      uri: mongodb://localhost:27017/uber

jwt:
  secret: "your-secret-key-here"  # Change in production!
  expiration-ms: 3600000  # 1 hour
```

### 4. Run the Application

```bash
./mvnw spring-boot:run
```

The application will start on `http://localhost:8081`

## 📚 API Endpoints

### Authentication (Public)
- `POST /api/auth/register` - Register a new user
- `POST /api/auth/login` - Login and get JWT token

### User Endpoints (Requires USER role)
- `POST /api/v1/rides` - Create a ride request
- `GET /api/v1/user/rides` - Get all rides for logged-in user

### Driver Endpoints (Requires DRIVER role)
- `GET /api/v1/driver/rides/requests` - Get all pending ride requests
- `POST /api/v1/driver/rides/{rideId}/accept` - Accept a ride request

### Ride Management (Authenticated)
- `POST /api/v1/rides/{rideId}/complete` - Complete a ride

## 🧪 Testing

### Using the Test Interface

1. Start the application
2. Open `http://localhost:8081/test.html` in your browser
3. Use the interactive interface to test all endpoints

### Using cURL

**Register a User:**
```bash
curl -X POST http://localhost:8081/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"john","password":"password123","role":"ROLE_USER"}'
```

**Login:**
```bash
curl -X POST http://localhost:8081/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"john","password":"password123"}'
```

**Create a Ride (use token from login):**
```bash
curl -X POST http://localhost:8081/api/v1/rides \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN_HERE" \
  -d '{"pickupLocation":"123 Main St","dropLocation":"456 Oak Ave"}'
```

## 📁 Project Structure

```
src/main/java/com/Shubham/uber/
├── config/          # Security, JWT configuration
├── controller/      # REST API endpoints
├── service/         # Business logic
├── repository/      # MongoDB data access
├── model/           # User and Ride entities
├── dto/             # Request/Response objects
└── exception/       # Error handling
```

## 🔐 Security

- JWT tokens for authentication
- BCrypt password hashing
- Role-based access control
- Protected endpoints require valid JWT token
- Input validation on all requests

## 📝 Request/Response Examples

### Register Request
```json
{
  "username": "john",
  "password": "password123",
  "role": "ROLE_USER"
}
```

### Login Response
```json
{
  "token": "eyJhbGciOiJIUzUxMiJ9..."
}
```

### Create Ride Request
```json
{
  "pickupLocation": "123 Main Street",
  "dropLocation": "456 Oak Avenue"
}
```

## 🐛 Troubleshooting

**MongoDB not running:**
```bash
brew services start mongodb/brew/mongodb-community
```

**Port 8081 already in use:**
Update `server.port` in `application.yaml`

**Connection refused:**
Ensure MongoDB is running on `localhost:27017`

## 📄 License

This project is for educational purposes.

## 👤 Author

Shubham

---

**Note:** This is a backend API project. For a complete application, you would need a frontend client to interact with these endpoints.
