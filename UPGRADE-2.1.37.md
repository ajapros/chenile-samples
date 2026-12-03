# Upgrade to Chenile 2.1.37

All current framework parents, explicit Chenile dependencies, version properties
and generation metadata target 2.1.37. Application artifact versions are unchanged.

The 22 build roots cover all 86 tracked POMs. Clean Maven install builds pass with
**119 passing tests**, zero failures and zero errors. The external BDD client is
compiled with `-DskipTests`; its separately hosted scenarios are not executed.

| Build root | Passing tests | Verification |
| --- | ---: | --- |
| `s1` | 5 | Clean Maven install passed |
| `m1` | 0 | Clean Maven install passed |
| `secservice` | 5 | Clean Maven install passed |
| `secmonolith` | 0 | Clean Maven install passed |
| `student-query-service` | 5 | Clean Maven install passed |
| `order-query-service` | 10 | Clean Maven install passed |
| `foo-interceptor` | 6 | Clean Maven install passed |
| `how_to_extend_chenile_service` | 10 | Clean Maven install passed |
| `how_to_extend_chenile_service_multitenant_pubsub` | 14 | Clean Maven install passed |
| `mqtt-multi-client-sample/employee` | 4 | Clean Maven install passed |
| `mqtt-multi-client-sample/employeed` | 0 | Clean Maven install passed |
| `mqtt-multi-client-workflow-sample/issue` | 10 | Clean Maven install passed |
| `mqtt-multi-client-workflow-sample/issued` | 0 | Clean Maven install passed |
| `service-with-persistence` | 17 | Clean Maven install passed |
| `chenile-bdd-sample` | 0 | Test compilation only; external servers required |
| `owiz-tut` | 0 | Clean Maven install passed |
| `scheduler-sample` | 5 | Clean Maven install passed |
| `p1` | 2 | Clean Maven install passed |
| `bulk-upload-process-sample` | 2 | Clean Maven install passed |
| `feed-orchestrator` | 2 | Clean Maven install passed |
| `service-registry-sample` | 0 | Clean Maven install passed |
| `security-auth-sample` | 22 | Clean Maven install passed |

## Compatibility changes

The Foo interceptor health-check override now sends `x-chenile-trajectory-id`,
the standard header used by the corrected framework health-check handler. Its
existing assertion verifies the trajectory-specific health checker is selected.

## Verification limits

Docker-backed MQTT, security and process tests ran through Testcontainers.
The feed transport tests validate RabbitMQ work envelopes without a live broker.
A successful build does not verify every optional Docker/Kubernetes deployment
or manually operated broker configuration. The external BDD client remains the
only root built with skipped test execution.

## Release alignment

The verified source commit is tagged with the matching annotated Chenile release
tag, `2.1.37`, after framework publication. These samples remain on the published
release while the framework working branches develop 2.1.38.
