# Chenile Sample Applications

Examples of [Chenile](https://chenile.org) services, workflows, queries, messaging,
security, scheduling and process orchestration.

The samples target **Chenile 2.1.36**, including their generation metadata. Sample
application versions are independent of the framework version. Samples follow
published framework releases, while framework development can advance separately.

## Start here

- Start with [`s1`](s1/) for a service and trajectory-specific implementation, then
  [`m1`](m1/) to package it as a runnable mini-monolith.
- Use [`order-query-service`](order-query-service/) for a focused query example.
- Use [`scheduler-sample`](scheduler-sample/) for a runnable event-driven schedule.
- For process orchestration, compare the Kafka server/worker layout in [`p1`](p1/)
  with the JDBC worker queue in [`bulk-upload-process-sample`](bulk-upload-process-sample/).

## Sample catalog

### Services, workflows and extensions

| Sample | What it demonstrates |
| --- | --- |
| [`s1`](s1/) | Service API/implementation modules and an alternate implementation selected by trajectory `t1`. |
| [`m1`](m1/) | A mini-monolith that packages `s1`, with OpenAPI and service-registry metadata generation. |
| [`foo-interceptor`](foo-interceptor/) | A custom interceptor and trajectory-dependent behavior. |
| [`how_to_extend_chenile_service`](how_to_extend_chenile_service/) | Extending the Vehicle entity and workflow while retaining the base service and persistence table. |
| [`how_to_extend_chenile_service_multitenant_pubsub`](how_to_extend_chenile_service_multitenant_pubsub/) | Independent tenant-specific Vehicle extensions, tenant-aware workflow actions and datasource routing in one JVM. |
| [`owiz-tut`](owiz-tut/) | OWIZ orchestration examples. |

### Queries and persistence

| Sample | What it demonstrates |
| --- | --- |
| [`student-query-service`](student-query-service/) | Metadata-driven queries using MyBatis mapper and query-definition files, verified with Cucumber. |
| [`order-query-service`](order-query-service/) | Nested orders/order-lines results, filtering and pagination at the order level. |
| [`service-with-persistence`](service-with-persistence/) | A JPA-backed Price service and its `priced` deployment. |
| [`chenile-bdd-sample`](chenile-bdd-sample/) | BDD tests against a separately running Price service and Keycloak server. |

### Messaging and service discovery

| Sample | What it demonstrates |
| --- | --- |
| [`mqtt-multi-client-sample`](mqtt-multi-client-sample/) | Employee data synchronized between cloud and tenant-specific edges using MQTT and the cloud-edge switch. |
| [`mqtt-multi-client-workflow-sample`](mqtt-multi-client-workflow-sample/) | The cloud/edge pattern applied to an Issue workflow, including tasks and transitions. |
| [`service-registry-sample`](service-registry-sample/) | A central registry, Admin UI, remote registration by two mock services and restart-idempotency checks. |

### Security

| Sample | What it demonstrates |
| --- | --- |
| [`secservice`](secservice/) | Declarative service security with normal/premium authorization scenarios. |
| [`secmonolith`](secmonolith/) | A runnable deployment of `secservice` with Keycloak integration. |
| [`security-auth-sample`](security-auth-sample/) | Application-owned auth persistence, an auth server, gateway, protected services and a React demo UI. |

### Scheduling and process orchestration

| Sample | What it demonstrates |
| --- | --- |
| [`scheduler-sample`](scheduler-sample/) | Quartz schedules raising Chenile events, idempotent report work items and worker deployment options. |
| [`p1`](p1/) | A process server and separate Kafka worker mini-monolith, typed worker listeners, triggers and database schedules. Worker hooks are scaffolding to implement before submitting real workloads. |
| [`bulk-upload-process-sample`](bulk-upload-process-sample/) | CSV uploads split into groups and chunks, durable outbox dispatch, JDBC workers, aggregation, reports and audit records. |
| [`feed-orchestrator`](feed-orchestrator/) | Separate feed orchestration and ingestion modules, with `WorkerDto` envelopes dispatched over RabbitMQ. |

The linked directories contain source code and, where available, detailed run
instructions. Runtime requirements differ between samples; a successful Maven
build does not exercise every Docker or Kubernetes deployment.

## Build and test

Use **Java 25** and **Maven**. Docker must be running for tests that use
Testcontainers, including the MQTT, security and Kafka process examples. The
optional React UI in `security-auth-sample/demo-ui` also needs Node.js and npm.

There is no repository-wide root POM. Run Maven in the relevant sample build
root, or select its POM explicitly. For example, from this repository's root:

```bash
mvn -f order-query-service/pom.xml install -B -ntp
```

Build shared sample services before their consuming deployments:

| First build | Then build |
| --- | --- |
| `s1` | `m1` |
| `secservice` | `secmonolith` |
| `mqtt-multi-client-sample/employee` | `mqtt-multi-client-sample/employeed` |
| `mqtt-multi-client-workflow-sample/issue` | `mqtt-multi-client-workflow-sample/issued` |

For example:

```bash
mvn -f s1/pom.xml install -B -ntp
mvn -f m1/pom.xml install -B -ntp
```

Each other top-level sample has its own Maven reactor or standalone POM. Build
multi-module samples from their parent directory so Maven includes their child
modules. Published Chenile dependencies resolve from Maven Central.

### External BDD client

`chenile-bdd-sample` requires Keycloak on port `8180` and the Price service on port
`8080`, configured as described in [its README](chenile-bdd-sample/README.md).
To compile that client without running its external-server tests:

```bash
mvn -f chenile-bdd-sample/pom.xml install -B -ntp -DskipTests
```

### Run a scheduler locally

The scheduler sample can run with its H2 configuration:

```bash
cd scheduler-sample
mvn spring-boot:run
```

Its schedule raises `scheduledReport` every 30 seconds and enqueues a report work
item. See [the scheduler guide](scheduler-sample/README.md) for worker execution,
Postgres, clustered Quartz and Kubernetes options. For the other runnable
deployments, follow the guide in their sample directory.

## Upgrade verification

The [2.1.36 verification report](UPGRADE-2.1.36.md) records all **22 build roots**
covering **86 POMs**, **127 passing tests**, compatibility changes and runtime
verification limits. The external BDD client was compiled; its separately hosted
integration scenarios were not run. Those results describe the recorded upgrade
verification, rather than every possible runtime deployment.
