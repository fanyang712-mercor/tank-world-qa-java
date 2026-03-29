# Tank World QA Automation (Java)

A Java Maven QA automation project created around the `tank-world-game` system.

## Goal
Validate critical gameplay rules using automated tests and supporting QA documentation.

## Coverage
- health and damage behavior
- score updates when enemies are destroyed
- game-over transitions
- collision blocking logic
- spawn coordinate validity

## Tech Stack
- Java 17
- Maven
- JUnit 5

## How to Run
```bash
mvn test
```

## Why this works for QA / SDET
This repo shows that I can:
- identify testable business / gameplay rules
- separate system logic from test assertions
- document a practical test strategy
- automate regression checks for core functionality
