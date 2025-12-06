# 🚗 Uber Rideshare Backend - Presentation Guide

## Project Overview
A complete RESTful API backend for a rideshare application built with:
- **Spring Boot 3.2.0**
- **MongoDB** (NoSQL database)
- **Spring Security** with JWT authentication
- **Role-based access control** (USER and DRIVER roles)

---

### 1. **Project Structure** (
Show the well-organized codebase:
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

### 2. **Key Features Implemented** 

#### ✅ Authentication & Authorization
- User registration with role validation
- JWT-based login system
- Role-based access control (USER vs DRIVER)
- Secure password hashing (BCrypt)

#### ✅ Ride Management
- Users can create ride requests
- Drivers can view pending rides
- Drivers can accept rides
- Rides can be completed
- Users can view their ride history

#### ✅ Security Features
- JWT token authentication
- Protected endpoints
- Input validation
- Global exception handling

#### ✅ Database
- MongoDB integration
- Proper entity relationships
- Repository pattern

---

## 🎯 Demo Flow (5-7 minutes)

### Step 1: Show the Test Interface
1. Open browser: `http://localhost:8081/test.html`
2. Explain: "This is a test interface I created to demonstrate all API endpoints"

### Step 2: Register Users
**Register a User:**
- Username: `john`
- Password: `password123`
- Role: `ROLE_USER`
- Click "Register"
- Show: Success message

**Register a Driver:**
- Username: `driver1`
- Password: `password123`
- Role: `ROLE_DRIVER`
- Click "Register"
- Show: Success message

### Step 3: Login as User
- Username: `john`
- Password: `password123`
- Click "Login"
- **Highlight**: JWT token is generated and displayed
- Explain: "This token is used for authenticated requests"

### Step 4: Create a Ride (as User)
- Pickup: `123 Main Street`
- Drop: `456 Oak Avenue`
- Click "Create Ride"
- Show: Ride created with status "REQUESTED"
- **Note the Ride ID** (you'll need it later)

### Step 5: View User's Rides
- Click "Get My Rides"
- Show: List of rides created by the logged-in user

### Step 6: Login as Driver
- Logout/clear token (or use incognito)
- Login as `driver1`
- Show: New token generated

### Step 7: Driver Views Pending Rides
- Click "Get Pending Rides"
- Show: List of all REQUESTED rides
- **Highlight**: Driver can see rides from all users

### Step 8: Driver Accepts a Ride
- Enter the Ride ID from Step 4
- Click "Accept Ride"
- Show: Ride status changed to "ACCEPTED"
- Show: Driver ID is now assigned

### Step 9: Complete the Ride
- Enter the same Ride ID
- Click "Complete Ride"
- Show: Ride status changed to "COMPLETED"

---

## 💻 Code Highlights to Show

### 1. **Security Configuration** (`SecurityConfig.java`)
- Show how endpoints are protected
- Explain role-based access
- Point out JWT filter integration

### 2. **JWT Service** (`JwtService.java`)
- Show token generation
- Explain token validation
- Mention expiration (1 hour)

### 3. **Ride Service** (`RideService.java`)
- Show business logic
- Explain status transitions
- Show user authentication check

### 4. **Exception Handling** (`GlobalExceptionHandler.java`)
- Show centralized error handling
- Explain validation error responses
- Show custom exception types

### 5. **Entity Models**
- Show `User.java` - MongoDB document structure
- Show `Ride.java` - Ride entity with status tracking

---

## 🔧 Technical Details to Mention

### API Endpoints:
```
POST   /api/auth/register          - Register new user
POST   /api/auth/login             - Login and get JWT token
POST   /api/v1/rides               - Create ride (USER)
GET    /api/v1/user/rides          - Get user's rides (USER)
GET    /api/v1/driver/rides/requests - Get pending rides (DRIVER)
POST   /api/v1/driver/rides/{id}/accept - Accept ride (DRIVER)
POST   /api/v1/rides/{id}/complete - Complete ride
```

### Security:
- All endpoints except `/api/auth/**` require JWT token
- Token sent in `Authorization: Bearer <token>` header
- Roles: `ROLE_USER` and `ROLE_DRIVER`
- Passwords encrypted with BCrypt

### Database:
- MongoDB running on `localhost:27017`
- Database: `uber`
- Collections: `users`, `rides`

---

## 🎤 Presentation Script

### Opening (30 seconds)
"Hi, I've built a complete rideshare backend API using Spring Boot and MongoDB. It includes user authentication, role-based access control, and full ride management functionality."

### Main Demo (5-7 minutes)
Follow the demo flow above, explaining each step:
- "First, let me register users..."
- "Now I'll login and get a JWT token..."
- "As a user, I can create a ride request..."
- "As a driver, I can see and accept pending rides..."
- "Finally, I can complete the ride..."

### Code Walkthrough (2-3 minutes)
- Show key files in IDE
- Explain security configuration
- Show service layer logic
- Highlight exception handling

### Closing (30 seconds)
"This project demonstrates RESTful API design, JWT authentication, role-based security, MongoDB integration, and proper error handling. All endpoints are working and tested."

---

## ✅ Checklist Before Presentation

- [ ] MongoDB is running (`brew services list | grep mongodb`)
- [ ] Spring Boot app is running (`lsof -ti:8081`)
- [ ] Test page accessible (`http://localhost:8081/test.html`)
- [ ] Have test credentials ready (john/password123, driver1/password123)
- [ ] IDE ready with key files open
- [ ] Browser ready with test page

---

## 🐛 If Something Goes Wrong

**MongoDB not running:**
```bash
brew services start mongodb/brew/mongodb-community
```

**App not running:**
```bash
cd /Users/wizard/Downloads/uber
./mvnw spring-boot:run
```

**Can't access test page:**
- Check if app is running: `lsof -ti:8081`
- Try: `http://localhost:8081/test.html`

---

## 📊 What Makes This Project Good

1. **Complete Implementation** - All required endpoints working
2. **Security** - Proper JWT authentication and authorization
3. **Validation** - Input validation on all requests
4. **Error Handling** - Centralized exception handling
5. **Code Organization** - Clean separation of concerns
6. **Documentation** - Test interface for easy demonstration
7. **Best Practices** - Following Spring Boot conventions

---

## 🎯 Key Points to Emphasize

1. **Security First**: JWT tokens, password encryption, role-based access
2. **RESTful Design**: Proper HTTP methods, status codes, JSON responses
3. **Error Handling**: User-friendly error messages
4. **Database Design**: Proper MongoDB document structure
5. **Code Quality**: Clean, maintainable, well-organized code

Good luck with your presentation! 🚀

