# Swift Backend Task

## Overview
This project is a simple Java web server/application developed as part of a backend task. It implements 6 REST endpoints using the Light-4j framework and integrates with MongoDB (run via Docker) for data storage. The application fetches dummy user data from the JSON Placeholder `/users` endpoint.

## Task Description
Design a RESTful service with the following:
- Written in Light-4j, a lightweight Java web framework.
- Uses MongoDB (deployed using Docker) for data persistence.
- Utilizes dummy data from JSON Placeholder `/users` endpoint.

## REST Endpoints

| HTTP VERB | URL           | Description                                                                |
|-----------|---------------|----------------------------------------------------------------------------|
| GET       | /load         | Loads 10 users into DB, called automatically on application startup        |
| DELETE    | /users        | Deletes all users in the DB.                                               |
| DELETE    | /users/:userId| Deletes a specific user by `userId` from the DB.                           |
| GET       | /users/:userId| Retrieves a specific user by `userId` and returns data in JSON format.     |
| PUT       | /users        | Adds a new user to the DB with data from the request body, returns an error if `userId` exists. |
| POST      | /users/:userId| Updates an existing user by `userId` with data from the request body, returns an error if `userId` doesn’t exist. |

## User Data Format
The expected JSON structure for user data is:
```json
{
  "id": 1,
  "name": "Leanne Graham",
  "username": "Bret",
  "email": "Sincere@april.biz",
  "address": {
    "street": "Kulas Light",
    "suite": "Apt. 556",
    "city": "Gwenborough",
    "zipcode": "92998-3874",
    "geo": {
      "lat": "-37.3159",
      "lng": "81.1496"
    }
  },
  "phone": "1-770-736-8031 x56442",
  "website": "hildegard.org",
  "company": {
    "name": "Romaguera-Crona",
    "catchPhrase": "Multi-layered client-server neural-net",
    "bs": "harness real-time e-markets"
  }
}
```

## Implementation Notes
- The service can be created using `light-codegen` with an OpenAPI 3 spec or built from scratch.
- MongoDB is containerized using Docker.
- The `/load` endpoint fetches 10 users from JSON Placeholder on startup.
- Error handling includes appropriate status codes (e.g., 404 for non-existent `userId`, 409 for duplicate `userId` in PUT).

## Setup Instructions
1. Ensure Java, Maven, and Docker are installed.
2. Start MongoDB using Docker:
   - Run `docker run -d -p 27017:27017 --name mongodb mongo:latest`.
3. Clone the repository and navigate to the project directory.
4. Build and run the application:
   - Run `mvn clean compile exec:java`.
5. The `/load` endpoint will populate the DB on startup.
