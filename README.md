# Azure Cosmos DB Java Demo

This project demonstrates how to connect and interact with Azure Cosmos DB using Java and Maven.

## Features

- Connect to Azure Cosmos DB
- Create Database
- Create Container
- Insert Item into Container
- Perform basic NoSQL operations using Azure SDK

---

## Tech Stack

- Java 17
- Maven
- Azure Cosmos DB
- Azure SDK for Java

---

## Project Structure

```text
src/
 └── main/
      └── java/
           └── com/example/App.java
```

---

## Setup Instructions

### 1. Clone Repository

```bash
git clone https://github.com/your-username/azure-cosmosdb-java-demo.git
```

### 2. Configure Credentials

Update the following values inside `App.java`:

```java
String endpoint = "YOUR_ENDPOINT";
String key = "YOUR_KEY";
```

### 3. Build Project

```bash
mvn clean install
```

### 4. Run Application

```bash
mvn exec:java -Dexec.mainClass="com.example.App"
```

---

## Sample Output

```text
Database created: myDatabase
Container created: myContainer
Item inserted successfully
```

---

## Learning Outcomes

This project helped in understanding:

- Azure Cosmos DB integration with Java
- NoSQL database concepts
- Azure SDK usage
- Cloud database operations
- Maven dependency management

---

## Author

Harsh Rajvardhan
