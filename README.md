# Street League

Street League is a web application with an Angular frontend and a set of Spring Boot microservices.

## Project structure

- `frontend/streetLeague/` — Angular 17 web client.
- `gatewayApi/` — API gateway.
- `discoveryServer/` — Eureka service registry.
- `configServer/` — Spring Cloud Config server.
- `sponsorMs/`, `productMS/`, `reclamationMS/`, `forumms/`, `messageriems/`, `equipeMs/`, `eventMs/`, `Infrastructure_ms/` — application services.
- `shared/` — shared Java module.
- `docker-compose.yml` — local backing services and container-based deployment configuration.

The backend modules use Java 17, Spring Boot 3.4, and Maven. MongoDB and MySQL are used by different services; Keycloak provides identity and JWT authentication.

## Prerequisites

- Node.js and npm
- Java 17 and Maven
- Docker Desktop / Docker Compose (for local databases and Keycloak)

## Run the frontend

```shell
cd frontend/streetLeague
npm install
npm start
```

Open [http://localhost:4200](http://localhost:4200). The Angular development server uses the proxy configuration in `proxy.conf.json`. The frontend can be built with `npm run build`, tested with `npm test`, and linted with `npm run lint`.

## Run backend services

Each backend service has its own `pom.xml`; there is no root Maven build. To build or run a service, change to its directory and use Maven, for example:

```shell
cd gatewayApi
mvn test
mvn spring-boot:run
```

The `sponsorMs` module depends on the shared module. Install it to your local Maven repository before building or running that service:

```shell
cd shared
mvn install
```

Most application services expect the Config Server, Eureka, Keycloak, and their configured database to be available. The Config Server reads its configuration from a Git repository; supply `GIT_URI`, `GIT_USERNAME`, and `GIT_TOKEN` through your local environment as needed. Do not commit credentials or local `.env` files.

## Local dependencies and containers

To start the development databases and Keycloak with Docker Compose:

```shell
docker compose up -d mongodb mysqldb keycloak
```

The Compose file also defines the application service containers, but refers to pre-built images under `${NGROK_URL}`. Configure that value and the Config Server's Git settings before starting those containers. The Compose Keycloak setup runs in development mode; configure realms and clients required by the application separately.

## Service ports

| Component | Port |
| --- | ---: |
| Keycloak | 8080 |
| Config Server | 8888 |
| Eureka Discovery Server | 8761 |
| API Gateway | 8083 |
| Sponsor service | 8082 |
| Messaging service | 8084 |
| Forum service | 8085 |
| Product service | 8086 |
| Reclamation service | 8087 |
| Infrastructure service | 8090 |
| Team service | 8091 |
| Event service | 8092 |

These are the ports configured for the Compose deployment; individual service configuration can be overridden with environment variables.
