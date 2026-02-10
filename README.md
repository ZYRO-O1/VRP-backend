# Vehicle Rent Platform - Backend

Spring Boot REST API for Vehicle Renting Platform.

## Tech Stack
- Java 17
- Spring Boot 3.2.0
- Spring Security + JWT
- Spring Data JPA
- PostgreSQL
- Maven
- Docker

## Project Structure
```
backend/
├── src/main/java/com/vehiclerent/
│   ├── model/              # Entity classes
│   ├── repository/         # JPA repositories
│   ├── controller/         # REST controllers
│   ├── service/            # Business logic
│   ├── dto/                # Data Transfer Objects
│   ├── config/             # Configuration classes
│   └── VehicleRentApplication.java
├── src/main/resources/
│   └── application.properties
├── pom.xml
└── Dockerfile
```

## Running Locally

### Prerequisites
- Java 17
- Maven
- PostgreSQL

### Steps
1. Update database credentials in `application.properties`
2. Run: `mvn spring-boot:run`
3. API will be available at `http://localhost:8080`

## Running with Docker
```bash
docker build -t vehicle-rent-backend .
docker run -p 8080:8080 vehicle-rent-backend
```

## API Endpoints

### Authentication
- POST `/api/auth/register` - Register new user
- POST `/api/auth/login` - Login

### Vehicles
- GET `/api/vehicles` - Get all vehicles
- GET `/api/vehicles/{id}` - Get vehicle by ID
- POST `/api/vehicles` - Create vehicle (Owner only)
- PUT `/api/vehicles/{id}` - Update vehicle (Owner only)
- DELETE `/api/vehicles/{id}` - Delete vehicle (Owner only)

### Bookings
- POST `/api/bookings` - Create booking (Customer only)
- GET `/api/bookings/customer/{id}` - Get customer bookings
- GET `/api/bookings/owner/{id}` - Get owner bookings
- PUT `/api/bookings/{id}/approve` - Approve booking (Owner only)
- PUT `/api/bookings/{id}/reject` - Reject booking (Owner only)
- PUT `/api/bookings/{id}/complete` - Complete booking

### Admin
- GET `/api/admin/users` - Get all users
- PUT `/api/admin/users/{id}/approve` - Approve user
- PUT `/api/admin/users/{id}/suspend` - Suspend user
- GET `/api/admin/bookings` - Get all bookings
