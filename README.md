# PsyCare: API

Backend of PsyCare, a healthcare app where patients book appointments and doctors manage them. Built during my internship at Proxym-IT.

The mobile app is in [PsyCare-frontend](https://github.com/RamezSaafi/PsyCare-frontend).

## What it does

- **Accounts** for patients and doctors, with JWT authentication (Spring Security)
- **Appointments:** book, change, confirm, cancel and complete, and list them by patient, doctor and status
- **Profiles** for patients and doctors, with picture upload

## Built with

Java 22 · Spring Boot 3.3 · Spring Security · Spring Data JPA · MySQL

## Run it

You need Java 22 and a local MySQL server. Set the database and your own `jwt.secret` in `src/main/resources/application.properties`, then:

```
./mvnw spring-boot:run
```

The API runs on http://localhost:8085.

| Route | Use |
|---|---|
| `/api/auth` | Register and log in |
| `/api/appointments` | Appointments and their status |
| `/api/doctors`, `/api/patients` | Profiles |
