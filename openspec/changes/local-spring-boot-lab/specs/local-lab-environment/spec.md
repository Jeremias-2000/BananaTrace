## ADDED Requirements

### Requirement: Docker Compose laboratory environment
The system SHALL provide a Docker Compose configuration that starts the legacy API, modern API, PostgreSQL, and RabbitMQ as one local laboratory environment.

#### Scenario: Start the local environment
- **WHEN** a developer runs the documented Compose startup command with Docker available
- **THEN** the four services SHALL start on the documented network and expose only their documented local ports.

#### Scenario: Configure service dependencies
- **WHEN** the environment starts with the documented default configuration
- **THEN** both APIs SHALL receive the database and broker connection settings through environment-based configuration.

### Requirement: Kubernetes local deployment
The system SHALL provide Kind cluster configuration and Kubernetes manifests that deploy the laboratory services into the dedicated `bananatrace-lab` namespace.

#### Scenario: Deploy to Kind
- **WHEN** a developer creates the documented Kind cluster and applies the documented manifests
- **THEN** the namespace, infrastructure services, API Deployments, and API Services SHALL be created successfully.

#### Scenario: Isolate laboratory resources
- **WHEN** the Kubernetes manifests are applied
- **THEN** every workload used by the laboratory SHALL carry labels identifying the BananaTrace laboratory and reside only in the `bananatrace-lab` namespace.

### Requirement: Resource-constrained workloads
The Kubernetes API workloads SHALL define CPU and memory requests and limits appropriate for controlled local demonstrations.

#### Scenario: Inspect resource limits
- **WHEN** a developer inspects either API Deployment after applying the manifests
- **THEN** the container specification SHALL include non-empty CPU and memory requests and limits.

### Requirement: Reproducible operating documentation
The repository SHALL document prerequisites, service ports, startup, validation, shutdown, and reset procedures for Compose and Kind.

#### Scenario: Follow the setup guide
- **WHEN** a developer follows the documented local setup from a clean checkout with the listed prerequisites
- **THEN** the developer SHALL be able to reach the health and identification endpoints of both APIs.
