# Expense Tracker API

REST API built with Spring Boot and PostgreSQL
to manage personal expenses.

## Technologies

- Java
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Docker
- Maven

## Features

- Create expense
- Get all expenses
- Get expense by id
- Update expense
- Delete expense
- Validation
- Global exception handling

## API Endpoints

### Create expense
POST /expenses

### Get all expenses
GET /expenses

### Get expense by id
GET /expenses/{id}

### Update expense
PUT /expenses/{id}

### Delete expense
DELETE /expenses/{id}

## Validation

The API validates:
- title not blank
- amount positive
- category not blank
- date not null

## Exception Handling

Custom validation error responses are handled globally using
@RestControllerAdvice.