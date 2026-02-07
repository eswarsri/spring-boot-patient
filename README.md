# Patient Management Application

A Spring Boot application for managing patient records.

## Prerequisites

1. **Java 21** or higher
2. **MySQL Database** running on `localhost:3306`
   - Database Name: `medcare`
   - Username: `root`
   - Password: `Es$My5ql`

## Setup Database

Ensure your MySQL server is running and create the database:

```sql
CREATE DATABASE medcare;
```

## Running the Application

Use the Maven Wrapper to run the application:

```bash
./mvnw spring-boot:run
```

The application will start on **port 8081**.

## API Endpoints

- **Create Patient**: `POST /api/v1/patients`
- **Get Patient**: `GET /api/v1/patients/{id}`
- **Get All Patients**: `GET /api/v1/patients`
- **Update Patient**: `PUT /api/v1/patients/{id}`
- **Delete Patient**: `DELETE /api/v1/patients/{id}`

## Sample Payloads

### Create Patient

**Endpoint:** `POST /api/v1/patients`

**Body:**
```json
{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@example.com",
  "phone": "555-123-4567",
  "dateOfBirth": "1985-06-15",
  "gender": "Male"
}
```
