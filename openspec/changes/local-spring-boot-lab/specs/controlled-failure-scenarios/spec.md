## ADDED Requirements

### Requirement: Laboratory-only failure controls
The system SHALL make failure controls available only when the explicit `lab` profile is enabled.

#### Scenario: Run outside the laboratory profile
- **WHEN** an API runs without the `lab` profile
- **THEN** it SHALL not expose an endpoint or command that initiates a controlled failure.

### Requirement: Controlled memory-pressure scenario
The system SHALL provide a documented memory-pressure scenario for a laboratory API with bounded input and a documented recovery procedure.

#### Scenario: Trigger memory pressure in the laboratory
- **WHEN** a developer enables the `lab` profile and follows the documented memory-pressure procedure
- **THEN** the selected laboratory workload SHALL exhibit elevated memory consumption within its configured resource limits or restart according to Kubernetes policy.

#### Scenario: Recover from memory pressure
- **WHEN** a developer executes the documented recovery procedure
- **THEN** the selected API SHALL return to a healthy state without modifying resources outside the laboratory environment.

### Requirement: Controlled service-down scenario
The system SHALL provide a documented service-down scenario that targets only a labeled laboratory API workload.

#### Scenario: Simulate service unavailability
- **WHEN** a developer follows the documented service-down procedure in the `bananatrace-lab` namespace
- **THEN** only the selected laboratory API workload SHALL become unavailable.

#### Scenario: Restore service availability
- **WHEN** a developer executes the documented recovery procedure for the service-down scenario
- **THEN** the selected API Deployment SHALL restore its configured replica count and healthy endpoint response.
