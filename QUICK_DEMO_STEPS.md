# Quick Demo Steps - Copy/Paste for Presentation

## Pre-Demo Setup (Do this first!)
1. Open terminal and verify MongoDB: `brew services list | grep mongodb`
2. Verify app is running: Open `http://localhost:8081/test.html` in browser
3. Open IDE with project files ready

---

## Demo Script (5-7 minutes)

### 1. Introduction
"Hi, I've built a complete rideshare backend API with Spring Boot and MongoDB. Let me show you how it works."

### 2. Register Users (1 min)
**Say:** "First, I'll register two users - one regular user and one driver."

**Do:**
- Register User: `john` / `password123` / `ROLE_USER`
- Register Driver: `driver1` / `password123` / `ROLE_DRIVER`
- Show success messages

### 3. Login & Get Token (30 sec)
**Say:** "Now I'll login as the user. Notice how a JWT token is generated."

**Do:**
- Login as `john` / `password123`
- **Point out:** Token displayed at bottom
- **Say:** "This token is used for all authenticated requests"

### 4. Create a Ride (30 sec)
**Say:** "As a user, I can create a ride request."

**Do:**
- Pickup: `123 Main Street`
- Drop: `456 Oak Avenue`
- Click "Create Ride"
- **Note the Ride ID** (copy it!)
- **Say:** "The ride is created with status REQUESTED"

### 5. View My Rides (20 sec)
**Say:** "Users can view all their rides."

**Do:**
- Click "Get My Rides"
- Show the list

### 6. Switch to Driver (30 sec)
**Say:** "Now let me login as a driver to see the other side."

**Do:**
- Login as `driver1` / `password123`
- Show new token generated

### 7. Driver Views Pending Rides (30 sec)
**Say:** "Drivers can see all pending ride requests."

**Do:**
- Click "Get Pending Rides"
- **Point out:** Shows the ride we just created
- **Say:** "This is how drivers find available rides"

### 8. Driver Accepts Ride (30 sec)
**Say:** "The driver can accept a ride request."

**Do:**
- Paste the Ride ID from step 4
- Click "Accept Ride"
- **Point out:** Status changed to ACCEPTED, driver ID assigned

### 9. Complete Ride (30 sec)
**Say:** "Finally, the ride can be completed."

**Do:**
- Use same Ride ID
- Click "Complete Ride"
- **Point out:** Status changed to COMPLETED

### 10. Code Walkthrough (2-3 min)
**Say:** "Let me show you the key code components."

**Show in IDE:**
1. **SecurityConfig.java** - "This configures endpoint security and JWT authentication"
2. **JwtService.java** - "This handles token generation and validation"
3. **RideService.java** - "This contains the business logic for ride management"
4. **GlobalExceptionHandler.java** - "This provides centralized error handling"
5. **User.java & Ride.java** - "These are the MongoDB document models"

### 11. Closing (30 sec)
**Say:** "This project demonstrates:
- Complete RESTful API implementation
- JWT-based authentication and authorization
- Role-based access control
- MongoDB integration
- Proper error handling and validation
- Clean, maintainable code structure

All endpoints are working and tested. Thank you!"

---

## Backup: If Test Page Doesn't Work

Use curl commands in terminal:

```bash
# Register user
curl -X POST http://localhost:8081/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"john","password":"password123","role":"ROLE_USER"}'

# Login
curl -X POST http://localhost:8081/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"john","password":"password123"}'

# Create ride (use token from login)
curl -X POST http://localhost:8081/api/v1/rides \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN_HERE" \
  -d '{"pickupLocation":"123 Main St","dropLocation":"456 Oak Ave"}'
```

---

## Key Talking Points

✅ **Security**: "JWT tokens ensure secure authentication"
✅ **Roles**: "Different permissions for users vs drivers"
✅ **Status Flow**: "REQUESTED → ACCEPTED → COMPLETED"
✅ **Error Handling**: "User-friendly error messages"
✅ **Validation**: "Input validation on all endpoints"
✅ **Database**: "MongoDB for flexible document storage"

---

**Time: ~7-10 minutes total**
**Practice this flow once before presenting!**

