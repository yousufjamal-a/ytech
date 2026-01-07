# Starting the Spring Boot Backend

## Prerequisites
1. ✅ PostgreSQL is installed and running
2. ✅ Database `ytech_db` exists
3. ✅ PostgreSQL user `postgres` with password `ytech534` has access

## Starting the Backend

### Option 1: Using Maven Wrapper (Recommended)
```powershell
cd c:\Users\L\ytech-backend\backend
.\mvnw.cmd spring-boot:run
```

### Option 2: Using Maven (if installed)
```powershell
cd c:\Users\L\ytech-backend\backend
mvn spring-boot:run
```

### Option 3: Using IDE
- Open the project in IntelliJ IDEA or Eclipse
- Run `YtechBackendApplication.java` as a Java Application

## Verify Backend is Running

Once started, you should see:
```
Started YtechBackendApplication in X.XXX seconds
```

The backend will be available at:
- **URL**: http://localhost:8080
- **API Endpoint**: http://localhost:8080/api/products

## Test the API

Open your browser or use curl:
```powershell
# Test products endpoint
curl http://localhost:8080/api/products

# Test specific product
curl http://localhost:8080/api/products/1

# Test category filter
curl http://localhost:8080/api/products/category/phone
```

## Database Connection

If you see connection errors, check:
1. PostgreSQL service is running
2. Database `ytech_db` exists
3. Credentials in `application.properties` are correct:
   - URL: `jdbc:postgresql://localhost:5432/ytech_db`
   - Username: `postgres`
   - Password: `ytech534`

## Troubleshooting

### Port 8080 already in use
Change port in `application.properties`:
```properties
server.port=8081
```

### Database connection failed
1. Check PostgreSQL is running: `Get-Service postgresql*`
2. Verify database exists: Connect to PostgreSQL and run `\l`
3. Check credentials in `application.properties`

### Maven build fails
Run with clean:
```powershell
.\mvnw.cmd clean spring-boot:run
```

## Frontend Connection

Make sure your React app `.env` file has:
```
REACT_APP_API_URL=http://localhost:8080/api
```

Then restart your React app to connect to the backend.

