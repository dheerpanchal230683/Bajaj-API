# Bajaj Finserv Health Challenge - REST API

## About
REST API built with **Spring Boot 3.2** for the Bajaj Finserv Health Dev Challenge.

**Student Details:**
- **Name:** Dheer Panchal
- **DOB:** 07/11/2005
- **Email:** dheerpanchal230683@acropolis.in
- **Roll No:** 0827CI231035

## API Endpoints

### POST /bfhl
Processes an input array and returns categorized results.

**Request:**
```json
{
  "data": ["1", "2", "a", "b", "@", "#"]
}
```

**Response:**
```json
{
  "user_id": "dheer_panchal_07112005",
  "email": "dheerpanchal230683@acropolis.in",
  "roll_number": "0827CI231035",
  "is_success": true,
  "even_numbers": ["2"],
  "odd_numbers": ["1"],
  "alphabets": ["A", "B"],
  "special_characters": ["@", "#"],
  "sum_of_numbers": 3,
  "alternating_caps_reverse": "bA"
}
```

### GET /bfhl
Returns operation code.

**Response:**
```json
{
  "operation_code": 1
}
```

## Running Locally
```bash
./mvnw spring-boot:run
```

## Running Tests
```bash
./mvnw test
```

## Tech Stack
- Java 17
- Spring Boot 3.2.1
- Maven
