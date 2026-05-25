# Bajaj Finserv Health - Qualifier 1 Submission

## Student Information
- **Name:** John Doe
- **Registration Number:** REG12347
- **Email:** john@example.com
- **Question Assigned:** Question 1 (Odd Registration Number)

---

## Project Details

### Technology Stack
- **Language:** Java 17
- **Framework:** Spring Boot 3.2.0
- **Build Tool:** Maven 3.9.16
- **Architecture:** Clean layered architecture with service, model, and runner components

### Project Structure
```
com.bajajfinserv.health.qualifier1
├── Qualifier1Application.java          # Main Spring Boot application
├── model/
│   ├── RegistrationRequest.java        # Student registration payload
│   ├── WebhookResponse.java            # API response with webhook URL & token
│   └── FinalQueryRequest.java          # Final SQL query submission payload
├── service/
│   └── WebhookService.java             # Handles all API interactions
└── runner/
    └── StartupRunner.java              # CommandLineRunner for automatic execution
```

---

## Solution Approach

### Question 1: Highest Salary Not Paid on 1st of Month

**Requirement:** Find the highest salary that was credited NOT on the 1st day of any month, along with employee details.

**SQL Query:**
```sql
SELECT p.AMOUNT AS SALARY,
       CONCAT(e.FIRST_NAME, ' ', e.LAST_NAME) AS NAME,
       TIMESTAMPDIFF(YEAR, e.DOB, CURDATE()) AS AGE,
       d.DEPARTMENT_NAME
FROM PAYMENTS p
JOIN EMPLOYEE e ON p.EMP_ID = e.EMP_ID
JOIN DEPARTMENT d ON e.DEPARTMENT = d.DEPARTMENT_ID
WHERE DAY(p.PAYMENT_TIME) <> 1
ORDER BY p.AMOUNT DESC
LIMIT 1;
```

**Query Explanation:**
1. **JOIN Operations:** Links PAYMENTS → EMPLOYEE → DEPARTMENT tables
2. **WHERE Clause:** Filters out payments made on the 1st day (`DAY(p.PAYMENT_TIME) <> 1`)
3. **ORDER BY:** Sorts by salary in descending order
4. **LIMIT 1:** Returns only the highest salary record
5. **Calculated Fields:**
   - `SALARY`: Payment amount
   - `NAME`: Concatenated first and last name
   - `AGE`: Years between DOB and current date
   - `DEPARTMENT_NAME`: Employee's department

---

## Application Flow

### Startup Sequence
1. **Spring Boot Initialization**
   - Application starts via `Qualifier1Application.main()`
   - Spring context loads all beans

2. **CommandLineRunner Execution**
   - `StartupRunner.run()` executes automatically after context initialization
   
3. **Step 1: Student Registration**
   - POST request to: `https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA`
   - Payload: Student name, regNo, email
   - Response: Webhook URL and JWT access token

4. **Step 2: SQL Query Submission**
   - POST request to the received webhook URL
   - Authorization: Bearer token from Step 1
   - Payload: Final SQL query as JSON

5. **Application Shutdown**
   - Logs completion status
   - Exits gracefully

---

## Build & Run Instructions

### Prerequisites
- JDK 17 or higher
- Maven 3.9.x
- Internet connection (for API calls)

### Build Commands

**Option 1: Using build script**
```cmd
build.cmd
```

**Option 2: Using Maven directly**
```cmd
mvn clean package -DskipTests
```

**Output:** `target/qualifier-1-0.0.1.jar` (approximately 19.6 MB)

### Run Commands

**Option 1: Using run script**
```cmd
run.cmd
```

**Option 2: Using Java directly**
```cmd
java -jar target/qualifier-1-0.0.1.jar
```

---

## Configuration

### application.properties
```properties
# Student credentials
student.name=John Doe
student.regNo=REG12347
student.email=john@example.com

# API endpoint
api.base.url=https://bfhldevapigw.healthrx.co.in/hiring

# Logging level
logging.level.com.bajajfinserv.health=INFO
```

**Note:** Update these values with your actual details before building.

---

## Code Quality Features

### Clean Architecture
- **Separation of Concerns:** Models, services, and runners are properly separated
- **Dependency Injection:** Spring's IoT container manages all dependencies
- **Single Responsibility:** Each class has one clear purpose

### Error Handling
- Try-catch blocks around all API calls
- Meaningful error messages logged
- Application exits with error code on failure

### Logging
- SLF4J with Logback (Spring Boot default)
- INFO level for normal operations
- ERROR level for exceptions
- Sensitive data (tokens) partially masked in logs

### Best Practices
- Immutable configuration via `@Value` annotations
- RESTful API interaction using `RestTemplate`
- Proper HTTP headers (Content-Type, Authorization)
- Clean variable and method names
- Inline comments explaining business logic

---

## Testing the Application

### Expected Console Output
```
=== Bajaj Finserv Health Qualifier 1 - Starting ===
Step 1: Registering student...
Registering student at: https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA
Registration successful. Webhook URL received.
Webhook URL: [received URL]
Access Token received: [first 10 chars]...
Step 2: Submitting final SQL query...
Submitting final query to webhook: [webhook URL]
SQL Query: SELECT p.AMOUNT AS SALARY, ...
Submission successful. Response: [API response]
Status Code: 200 OK
=== Process completed successfully ===
```

### Troubleshooting

**Issue:** Connection timeout
- **Solution:** Check internet connection and API endpoint availability

**Issue:** 401 Unauthorized
- **Solution:** Verify access token is correctly passed in Authorization header

**Issue:** 400 Bad Request
- **Solution:** Check JSON payload format matches API expectations

---

## GitHub Repository Setup

### Commands to Push
```bash
# Initialize repository (already done)
git init

# Add all files
git add .

# Commit
git commit -m "Final Bajaj Finserv Health Qualifier 1 submission"

# Add remote (replace with your GitHub username)
git remote add origin https://github.com/YOUR_USERNAME/qualifier1-bfh-java.git

# Push to GitHub
git push -u origin main
```

### Repository Contents
✅ Complete source code  
✅ Maven configuration (pom.xml)  
✅ Build scripts (build.cmd, run.cmd)  
✅ Documentation (README.md, SUBMISSION.md)  
✅ Compiled JAR file (target/qualifier-1-0.0.1.jar)  
✅ .gitignore for clean repository  

---

## Submission Checklist

- [x] Code follows clean architecture principles
- [x] SQL query correctly solves Question 1
- [x] Application executes automatically on startup
- [x] No manual endpoints/controllers required
- [x] Proper error handling implemented
- [x] Meaningful logging throughout
- [x] JAR file successfully built
- [x] Git repository initialized
- [x] Ready for GitHub push
- [x] Documentation complete

---

## JAR Download

**GitHub Raw Link Format:**
```
https://github.com/YOUR_USERNAME/qualifier1-bfh-java/raw/main/target/qualifier-1-0.0.1.jar
```

*(Update YOUR_USERNAME after creating GitHub repository)*

---

## Contact

For any queries regarding this submission:
- **Email:** john@example.com
- **Registration:** REG12347

---

**Submission Date:** May 25, 2026  
**Status:** ✅ Complete and Ready for Submission
