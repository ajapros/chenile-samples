# Chenile Sample Applications

These applications demonstrate the [Chenile framework](https://chenile.org).
All checked-in samples target the latest published framework release,
**Chenile 2.1.36**, including their generation metadata. They retain their own
application versions and do not follow unpublished framework development bumps.

## Build

Use Java 25 and Maven. Run `mvn install -B -ntp` in each sample build root.
Build shared sample services before the deployables that consume them:

- `s1`, then `m1`.
- `secservice`, then `secmonolith`.
- `mqtt-multi-client-sample/employee`, then `mqtt-multi-client-sample/employeed`.
- `mqtt-multi-client-workflow-sample/issue`, then `mqtt-multi-client-workflow-sample/issued`.

The other sample roots build independently. Docker is required by the MQTT,
security and process deployment tests that start their own test containers.
The BDD-client sample needs separately running Keycloak and price servers;
`mvn install -DskipTests` compiles it without running those external-server tests.

See [the 2.1.36 upgrade verification](UPGRADE-2.1.36.md) for the complete list of
22 build roots, test results and compatibility changes.

## Scheduler sample

`scheduler-sample` demonstrates event-based scheduling with `SchedulerDefinition`
and Chenile's trigger service. Schedules use Spring Boot Quartz, including its
clustered JDBC job-store option. See [its README](scheduler-sample/README.md) for
configuration and run commands.
