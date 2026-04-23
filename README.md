# 🏫 Smart Campus Resource Management API

## 📌 Overview

This project is a RESTful API developed using **JAX-RS (Jersey)** and deployed on **Apache Tomcat**.

It manages:

* Rooms
* Sensors
* Sensor Readings

The API demonstrates:

* RESTful architecture
* HATEOAS
* Filtering
* Sub-resources
* Error handling
* Logging

All data is stored in memory using Java collections.

---

## 🚀 Technology Stack

* Java
* JAX-RS (Jersey)
* Apache Tomcat
* Maven
* JSON

---

## ⚙️ Setup Instructions

### 1. Requirements

* Java 8+
* Maven
* Apache Tomcat

---

### 2. Clone Repository

```bash id="n4nslx"
git clone https://github.com/Dulinanethmal/smart-campus-api.git
cd smart-campus-api
```

---

### 3. Build Project

```bash id="ywx0lf"
mvn clean package
```

---

### 4. Deploy

Copy:

```id="rwzkzb"
target/smart-campus-api.war
```

into:

```id="p2mkc8"
<TOMCAT_HOME>/webapps/
```

Start Tomcat.

---

### 5. Test API

```bash id="votc7v"
curl http://localhost:8080/smart-campus-api/api/v1
```

---

## 🌐 Base URL

```id="dxxg0d"
http://localhost:8080/smart-campus-api/api/v1
```

---

## 📡 Endpoints

### Rooms

* GET /rooms
* POST /rooms
* GET /rooms/{id}
* DELETE /rooms/{id}

---

### Sensors

* GET /sensors
* GET /sensors?type=Temperature
* POST /sensors

---

### Readings

* GET /sensors/{id}/readings
* POST /sensors/{id}/readings

---

## ⚠️ Error Codes

* 400 → Bad Request
* 403 → Sensor under maintenance
* 404 → Not Found
* 409 → Conflict
* 422 → Invalid reference
* 500 → Internal Server Error

---

## 🧪 Sample cURL Commands

```bash id="sbg5rp"
BASE_URL="http://localhost:8080/smart-campus-api/api/v1"
```

Create room:

```bash id="oxkz5w"
curl -X POST "$BASE_URL/rooms" \
-H "Content-Type: application/json" \
-d '{"id":"ROOM-A1","name":"Engineering Lab","capacity":40}'
```

Get rooms:

```bash id="5nf3ru"
curl "$BASE_URL/rooms"
```

Create sensor:

```bash id="z5k63v"
curl -X POST "$BASE_URL/sensors" \
-H "Content-Type: application/json" \
-d '{"id":"TEMP-A1","type":"Temperature","status":"ACTIVE","currentValue":23.5,"roomId":"ROOM-A1"}'
```

Add reading:

```bash id="nb5y7c"
curl -X POST "$BASE_URL/sensors/TEMP-A1/readings" \
-H "Content-Type: application/json" \
-d '{"value":26.5}'
```

---

# 🧠 Conceptual Answers

---

## Part 1 – Service Architecture & Setup

### Q1: JAX-RS Resource Class Lifecycle

A fresh resource-class instance is built per each incoming HTTP request by JAX-RS. Any data which must be shared by multiple requests will not be stored in instance variables since JAX-RS generates new instances for each request. Shared data inside the application is stored in static data structures like HashMap or ArrayList inside one main class named DataStore. All resources share access to the same data through this approach. A demonstration uses HashMap at this project because of its simplicity but real-world situations with multiple users would need thread-safe ConcurrentHashMap to avoid concurrency problems.

---

### Q2: Why HATEOAS is Important in RESTful Design

HATEOAS helps clients browse API endpoints at runtime because server responses include links instead of fixed endpoint URLs. Using links for navigation eliminates direct client-server dependencies. The discovery endpoint returns links which point you back to resources such as rooms and sensors which you can follow to find additional API endpoints. With updated links a client will operate properly throughout API updates which leads to a system that stays flexible and simple to maintain.

---

## Part 2 – Room Management

### Q3: Returning IDs vs Full Room Objects in a List

Limiting responses to IDs only decreases response size at the cost of multiple additional client requests to get complete details and produces the N+1 request problem that extends response times and decreases system execution speed. Delivering complete objects improves efficiency because single responses contain all the required information for clients. Larger systems achieve optimal performance by delivering key summary details including ID, name and capacity instead of complex nested datasets.

---

### Q4: Is DELETE Idempotent in This Implementation?

Since multiple DELETE requests to the same URL produce identical end results they fulfill the definition of an idempotent operation. The initial request successfully deletes the resource but all subsequent requests receive a 404 Not Found status because the deleted resource cannot be found. A change in response code does not affect system state so the operation demonstrates an idempotent property.

---

## Part 3 – Sensor Operations & Linking

### Q5: Handling Unsupported Media Types with @Consumes

By using @Consumes(MediaType.APPLICATION_JSON) annotation the API restricts itself to accept only JSON formatted requests. Because JAX-RS runtime does not support any form besides JSON or XML or plain text it rejects such requests sending back an HTTP 415 Unsupported Media Type response. The system validates request data before calls to the resource methods which prevents the application from processing invalid data cases.

---

### Q6: Query Parameter vs Path Segment for Filtering

Filters use query parameters because they leave a resource's identity intact and only modify what you get back. Requests to /sensors show all sensors while /sensors?type=Temperature shows only the sensors with the specified type. Paths like /sensors/type/Temperature wrongly give access to an imaginary separate resource. Query parameters allow multiple filters to operate together because of their flexibility.

---

## Part 4 – Deep Nesting with Sub-Resources

### Q7: Benefits of the Sub-Resource Locator Pattern

A main resource can give control over nested paths requests by using the sub-resource locator pattern to another class. As an illustration, read requests received by SensorResource get passed on to SensorReadingResource. Sensors resource delegates reading operations to SensorReadingResource. The separation of concerns gets enhanced when this approach focuses a class on a single responsibility. Because of this approach the system becomes more maintainable while testable and extendable and it enables sensorId parameter transfer between resources to work smoothly.

---

## Part 5 – Advanced Error Handling, Exception Mapping & Logging

### Q8: Why HTTP 422 is More Semantically Accurate than 404

When a resource or endpoint does not exist we use HTTP 404 but a sensor created with an invalid room ID has a valid existing endpoint. Provided data is what’s incorrect. The request is valid yet business logic validation fails therefore HTTP 422 Unprocessable Entity fits this situation best. Using this status code provides better response information to the client.

---

### Q9: Cybersecurity Risks of Exposing Stack Traces

Stack traces display internal details that include file locations, system architecture information and class names. The knowledge gained from the traces enables attackers to pinpoint vulnerabilities that lead to system exploitation. Instead of revealing any internal information the system uses a global exception handler that catches errors before returning simple messages. Through this method the API security levels have been raised.

---

### Q10: Why Use JAX-RS Filters for Logging Instead of Manual Logger Calls

Logging is a cross cutting concern therefore it should not be included in each resource method. Because of JAX-RS filters you can make logging work at the global level for every request and response. Logging through JAX-RS filters provides request and response coverage across the whole system and proves consistent eliminates redundancy and maintains resource classes simple. A method on each API endpoint does not require manual logging because filter handles automatic request logging.

---

## 👤 Author

Dulina Nethmal Hettiarachchi
