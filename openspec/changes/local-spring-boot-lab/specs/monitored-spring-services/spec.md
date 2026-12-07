## ADDED Requirements

### Requirement: Independent legacy Spring Boot API
The system SHALL provide a Spring Boot API in its own service directory that builds and runs on Java 8 using a Spring Boot version compatible with Java 8.

#### Scenario: Build the legacy API
- **WHEN** a developer runs the documented build command for the legacy API with a compatible JDK
- **THEN** the build SHALL produce an executable application artifact without requiring the modern API build.

### Requirement: Independent modern Spring Boot API
The system SHALL provide a Spring Boot API in its own service directory that builds and runs on Java 21 using a Spring Boot version compatible with Java 21.

#### Scenario: Build the modern API
- **WHEN** a developer runs the documented build command for the modern API with a compatible JDK
- **THEN** the build SHALL produce an executable application artifact without requiring the legacy API build.

### Requirement: Runtime identification
Each API SHALL expose an HTTP identification endpoint that reports its service name, application version, and Java runtime version.

#### Scenario: Identify the legacy runtime
- **WHEN** a client requests the legacy API identification endpoint
- **THEN** the response SHALL identify the service as legacy and report a Java 8 runtime.

#### Scenario: Identify the modern runtime
- **WHEN** a client requests the modern API identification endpoint
- **THEN** the response SHALL identify the service as modern and report a Java 21 runtime.

### Requirement: Health visibility
Each API SHALL expose a health endpoint suitable for local orchestration checks.

#### Scenario: Check a running API
- **WHEN** an API has completed startup with its required local dependencies available
- **THEN** its health endpoint SHALL return a successful health status.
