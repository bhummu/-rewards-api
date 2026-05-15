# Retail Rewards API

## Overview
This is a Spring Boot application that calculates reward points for customers based on their transactions.

---

## Reward Rules
- 2 points for every dollar spent over $100
- 1 point for every dollar spent between $50 and $100

---

## API Endpoint

GET /api/rewards

### Example:
http://localhost:8080/api/rewards?from=2026-02-01&to=2026-04-30

---

## Sample Response

```json

{
  "customers": [
    {
      "customerId": 101,
      "customerName": "Alex",
      "monthly": [
        { "month": "2026-02", "points": 90 }
      ],
      "total": 110
    }
  ]
}


## Features
- Monthly reward calculation
- Total reward points
- Exception handling
- Unit testing

Tech Stack

Java
Spring Boot
H2 Database
Maven