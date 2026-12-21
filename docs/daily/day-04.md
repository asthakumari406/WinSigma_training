# Day 04 – REST Design and Validation

## Concepts Covered
- REST API naming conventions
- HTTP status codes
- Bean Validation
- Global exception handling
- Pagination and filtering
- API testing using Postman

## Implementation
- Added request validation using `@Valid`, `@NotBlank`, and `@Email`.
- Implemented global exception handling using `@RestControllerAdvice`.
- Created custom `ResourceNotFoundException`.
- Implemented standardized success and error response structures.
- Added customer search by name and email.
- Implemented pagination with deterministic sorting.
- Tested GET, POST, PUT, and DELETE endpoints.

