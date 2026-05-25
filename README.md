# Event Ledger API

A Spring Boot REST API for ingesting and querying financial account events.

---

## Features

- Create financial events
- Retrieve event by ID
- Retrieve events by account
- Pagination support for event listing
- Calculate account balance
- Idempotent event ingestion
- Out-of-order event handling
- Validation and exception handling
- Swagger/OpenAPI documentation
- Unit testing with JUnit
- Docker support
- H2 in-memory database

---

## Tech Stack

- Java 17
- Spring Boot
- Spring Data JPA
- H2 Database
- Maven
- Swagger/OpenAPI
- JUnit 5
- Docker

---

## APIs

### Create Event

POST `/events`

### Get Event By ID

GET `/events/{eventId}`

### Get Events By Account

GET `/events?account={accountId}&page=0&size=5`

### Get Account Balance

GET `/accounts/{accountId}/balance`

---

## Swagger Documentation

Swagger UI:

```text
http://localhost:8080/swagger-ui/index.html