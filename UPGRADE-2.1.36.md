# Upgrade to Chenile 2.1.36

Verified on November 27, 2026. Maven Central identifies 2.1.36 as the latest
published Chenile release. All sample framework parents, dependency pins,
framework version properties and `chenileVersion` generation metadata now select
that release. The samples keep their own application versions.

The 22 build roots below cover every one of the 86 tracked Maven POMs. All roots
pass `mvn install -B -ntp`, with the external BDD-client exception documented below.
The executed suites contain **127 passing tests**, with zero failures or errors.
Counts come from the final build logs, rather than stale XML reports in `target`.

| Sample build root | Verification |
| --- | --- |
| `bulk-upload-process-sample` | 2 tests passed |
| `chenile-bdd-sample` | Test sources compiled; external tests not run |
| `feed-orchestrator` | 2 tests passed |
| `foo-interceptor` | 6 tests passed |
| `how_to_extend_chenile_service` | 10 tests passed |
| `how_to_extend_chenile_service_multitenant_pubsub` | 14 tests passed |
| `m1` | Maven reactor passed |
| `mqtt-multi-client-sample/employee` | 4 tests passed |
| `mqtt-multi-client-sample/employeed` | Maven reactor passed |
| `mqtt-multi-client-workflow-sample/issue` | 18 tests passed |
| `mqtt-multi-client-workflow-sample/issued` | Maven reactor passed |
| `order-query-service` | 10 tests passed |
| `owiz-tut` | Maven reactor passed |
| `p1` | 2 tests passed |
| `s1` | 5 tests passed |
| `scheduler-sample` | 5 tests passed |
| `secmonolith` | Maven reactor passed |
| `secservice` | 5 tests passed |
| `security-auth-sample` | 22 tests passed |
| `service-registry-sample` | Maven reactor passed |
| `service-with-persistence` | 17 tests passed |
| `student-query-service` | 5 tests passed |

## External services and verification limits

`chenile-bdd-sample` is an integration client for a separately running price
service and Keycloak server (see its README). It passed
`mvn install -B -ntp -DskipTests`, including test compilation; its external-server
scenarios were not executed. This is the only sample built with skipped tests.

The MQTT, security and process deployment tests use Testcontainers and require
Docker. The feed transport tests verify the serialized RabbitMQ work envelope
without a live broker. A passing package build does not mean every sample's
manual Docker, Kubernetes, RabbitMQ or Postgres deployment was exercised.

## Compatibility fixes

- Updated Cucumber imports, Spring Boot 4 test/entity-scan imports and Cucumber
  Spring context registration, retaining existing behavioral scenarios.
- Converted numeric exception identifiers to the current string API and replaced
  `ChenileMqtt` with `ChenilePubSub`.
- Aligned query configuration with `query.datasources` and a default tenant;
  migrated MQTT configuration to `pubsub.mqtt` and registered the pub-sub runtime.
- Registered registry/sample entities and repositories in application configuration,
  and explicitly included the local registry and required Boot HATEOAS support.
- Supplied required base URLs and current Cucumber step wording. Employee audit
  scenarios supply the authenticated-user header used for `createdBy`.
- Migrated feed workers to `WorkerDto`, preserving execution configuration and the
  durable dispatch identity in the RabbitMQ envelope. Two Cucumber scenarios
  verify that transport contract; server and worker must be upgraded together.
- Replaced the removed `process-utils` artifact with `process-delegate`. Bulk
  upload now registers the durable outbox and its schema, uses a consistent sample
  tenant for submission/background work, and its existing integration tests drain
  both the outbox and JDBC work queue through the complete nested process cascade.

## Future upgrades

Samples follow the latest **published** release, even when the framework working
copies have advanced to a newer development version. The Chenile upgrade skill
includes inventorying, upgrading, building and committing all samples as a
required post-release step.
