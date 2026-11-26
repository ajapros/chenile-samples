Feature: Publish process work to RabbitMQ
  Scenario Outline: Preserve the durable worker envelope across transport
    Given a feed process with dispatch "dispatch-42" and worker type "<workerType>"
    When the process work is published
    Then the message retains its process, dispatch identity and execution configuration

    Examples:
      | workerType |
      | SPLITTER   |
      | EXECUTOR   |
