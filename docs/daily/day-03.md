# Day 03 - Spring Core and REST API

## Topics Covered

- Spring Core and Inversion of Control (IoC).
- Spring Beans and Bean Lifecycle.
- Dependency Injection (DI).
- Constructor Injection.
- Spring annotations and component scanning.
- Layered architecture: Controller, Service, Repository and Model.
- REST API fundamentals and HTTP methods.
- Data Transfer Objects (DTOs).
- Request validation using Jakarta Validation.
- API documentation using Swagger UI.
- Maven dependencies and application configuration.

### Features Implemented

- Created Customer model with ID, name and email fields.
- Implemented an in-memory Customer Repository.
- Generated unique customer IDs using AtomicLong.
- Implemented business logic in the Customer Service.
- Used constructor injection to inject the repository into the service.
- Created request and response DTOs.
- Implemented REST endpoints in the Customer Controller.
- Added request validation using @Valid, @NotBlank and @Email.
- Integrated Swagger UI and OpenAPI documentation.

### REST API Endpoints

| HTTP Method | Endpoint | Operation |
|---|---|---|
| GET | /api/customers | Get all customers |
| GET | /api/customers/{id} | Get customer by ID |
| POST | /api/customers | Create a customer |
| PUT | /api/customers/{id} | Update a customer |
| DELETE | /api/customers/{id} | Delete a customer |

### API Documentation

Swagger UI: http://localhost:8080/swagger-ui/index.html

OpenAPI JSON: http://localhost:8080/v3/api-docs

### Testing and Verification

Manually tested the API using Swagger UI.

- Created a customer using POST.
- Retrieved all customers using GET.
- Retrieved a customer by ID.
- Updated customer details using PUT.
- Deleted a customer using DELETE.
- Verified generated customer IDs.
- Tested validation for empty names and invalid email addresses.
- Confirmed that invalid requests return HTTP 400.
- Verified the OpenAPI documentation and Swagger UI.