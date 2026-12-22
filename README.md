# Parking Management API

REST API for vehicle parking management built with Java and Spring Boot. Controls vehicle entry, exit, parking spots and billing.

## Technologies

- Java 21
- Spring Boot
- Spring Data JPA
- MySql 8.0
- Maven
- Docker

## Features

- [ ] Register vehicle entry
- [ ] Register vehicle exit
- [ ] List parked vehicles
- [ ] Control available parking spots
- [ ] Calculate parking fee by time

## Project Structure

```
src/main/java
 └── com.parkingmanagement
      ├── controller
      ├── service
      ├── repository
      ├── model
      └── dto
```

## Endpoints

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| POST | `/api/vehicles/entry` | Register vehicle entry |
| POST | `/api/vehicles/exit/{plate}` | Register vehicle exit |
| GET | `/api/vehicles` | List parked vehicles |
| GET | `/api/vehicles/{plate}` | Find vehicle by plate |

## Author

Lucas Yohan Alencar
Software Engineer | Java Backend Developer
License

## How to Run

Clone the repository:

```bash
git clone https://github.com/Lucas-Yohan/parking-management.git

./mvnw spring-boot:run
```

This project is licensed under the MIT License.
