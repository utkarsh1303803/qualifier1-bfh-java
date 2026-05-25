# Quick Start Guide

## 🚀 Build & Run in 3 Steps

### Step 1: Configure Your Details
Edit `src/main/resources/application.properties`:
```properties
student.name=YOUR_NAME
student.regNo=YOUR_REG_NO
student.email=YOUR_EMAIL
```

### Step 2: Build the Project
```cmd
build.cmd
```
Or manually:
```cmd
mvn clean package -DskipTests
```

### Step 3: Run the Application
```cmd
run.cmd
```
Or manually:
```cmd
java -jar target/qualifier-1-0.0.1.jar
```

---

## 📤 Push to GitHub

```bash
# Create a new repository on GitHub first, then:
git remote add origin https://github.com/YOUR_USERNAME/qualifier1-bfh-java.git
git branch -M main
git push -u origin main
```

---

## 📦 JAR Download Link

After pushing to GitHub, your JAR will be available at:
```
https://github.com/YOUR_USERNAME/qualifier1-bfh-java/raw/main/target/qualifier-1-0.0.1.jar
```

---

## ✅ What This Application Does

1. **Registers** your details with Bajaj Finserv Health API
2. **Receives** webhook URL and JWT token
3. **Submits** the SQL query solution for Question 1
4. **Logs** all operations to console
5. **Exits** automatically when complete

---

## 🔍 Expected Output

```
=== Bajaj Finserv Health Qualifier 1 - Starting ===
Step 1: Registering student...
Registration successful. Webhook URL received.
Step 2: Submitting final SQL query...
Submission successful.
=== Process completed successfully ===
```

---

## 📋 SQL Query (Question 1)

Finds the highest salary NOT paid on the 1st of any month:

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

---

## 🛠️ Requirements

- ✅ JDK 17 or higher
- ✅ Maven 3.9.x
- ✅ Internet connection

---

## 📞 Need Help?

Check the detailed documentation:
- `README.md` - Complete project overview
- `SUBMISSION.md` - Detailed submission guide
- `pom.xml` - Maven configuration
