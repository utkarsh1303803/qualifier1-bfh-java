# Bajaj Finserv Health | Qualifier 1 | JAVA

## Project Overview

This is a Spring Boot Maven application that automatically executes on startup to:
1. Register student details with the Bajaj Finserv Health API
2. Receive webhook URL and JWT access token
3. Submit the SQL query solution for Question 1 (Odd regNo)

## Problem Statement - Question 1

**Task:** Find the highest salary that was credited NOT on the 1st day of any month.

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

## Project Structure

```
qualifier1-bfh-java/
├── src/
│   └── main/
│       ├── java/com/bajajfinserv/health/qualifier1/
│       │   ├── Qualifier1Application.java       # Main Spring Boot application
│       │   ├── model/
│       │   │   ├── RegistrationRequest.java     # Registration payload model
│       │   │   ├── WebhookResponse.java         # Webhook response model
│       │   │   └── FinalQueryRequest.java       # Final query payload model
│       │   ├── service/
│       │   │   └── WebhookService.java          # Handles API calls
│       │   └── runner/
│       │       └── StartupRunner.java           # CommandLineRunner for startup execution
│       └── resources/
│           └── application.properties           # Configuration properties
├── target/
│   └── qualifier-1-0.0.1.jar                    # Built JAR file
├── pom.xml                                       # Maven configuration
└── README.md                                     # This file
```

## Technical Stack

- **Java:** 17
- **Spring Boot:** 3.2.0
- **Build Tool:** Maven
- **Dependencies:**
  - spring-boot-starter-web
  - spring-boot-starter-json

## Configuration

Update `src/main/resources/application.properties` with your details:

```properties
student.name=John Doe
student.regNo=REG12347
student.email=john@example.com
api.base.url=https://bfhldevapigw.healthrx.co.in/hiring
```

## Build Instructions

### Prerequisites
- JDK 17 or higher installed
- JAVA_HOME environment variable set

### Build the Project

```bash
# Clean and build (skip tests)
mvnw.cmd clean package -DskipTests
```

This will generate: `target/qualifier-1-0.0.1.jar`

## Run Instructions

```bash
# Run the JAR file
java -jar target/qualifier-1-0.0.1.jar
```

The application will:
1. Start Spring Boot
2. Execute the CommandLineRunner
3. Register with the API
4. Submit the SQL query
5. Log all operations
6. Shut down automatically

## Submission Checklist

✅ Code pushed to GitHub  
✅ Final JAR in /target folder  
✅ Raw downloadable JAR link available  
✅ SQL query embedded in source code  
✅ Tested application.properties configuration  
✅ Clean, production-ready code  
✅ Proper exception handling  
✅ Meaningful logging  

## JAR Download Link

**Direct Download:** [qualifier-1-0.0.1.jar](https://github.com/YOUR_USERNAME/qualifier1-bfh-java/raw/main/target/qualifier-1-0.0.1.jar)

*(Update with your actual GitHub username after pushing)*

## GitHub Repository

**Repository URL:** https://github.com/YOUR_USERNAME/qualifier1-bfh-java

*(Update with your actual GitHub username)*

## Author

- **Name:** John Doe
- **Registration No:** REG12347
- **Email:** john@example.com

## License

This project is created for Bajaj Finserv Health Qualifier 1 assessment.
