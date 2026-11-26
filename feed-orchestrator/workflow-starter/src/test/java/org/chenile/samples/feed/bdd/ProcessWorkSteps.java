package org.chenile.samples.feed.bdd;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import java.util.Map;
import org.chenile.orchestrator.process.model.Process;
import org.chenile.orchestrator.process.model.WorkerDto;
import org.chenile.orchestrator.process.model.WorkerType;
import org.chenile.samples.configuration.MasterAmqProducer;
import org.chenile.samples.configuration.RabbitMQConfig;
import org.chenile.samples.configuration.RemoteWorkerStarterDelegator;
import org.mockito.ArgumentCaptor;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

public class ProcessWorkSteps {
    private final RabbitTemplate rabbit = mock(RabbitTemplate.class);
    private WorkerDto worker;

    @Given("a feed process with dispatch {string} and worker type {string}")
    public void work(String dispatchId, String workerType) {
        worker = new WorkerDto();
        worker.process = new Process();
        worker.process.id = "feed-42";
        worker.process.processType = "feed";
        worker.dispatchId = dispatchId;
        worker.workerType = WorkerType.valueOf(workerType);
        worker.execDef = Map.of("chunkSize", "25");
    }

    @When("the process work is published")
    public void publish() {
        new RemoteWorkerStarterDelegator(new MasterAmqProducer(rabbit)).start(worker);
    }

    @Then("the message retains its process, dispatch identity and execution configuration")
    public void envelope() throws Exception {
        ArgumentCaptor<Message> message = ArgumentCaptor.forClass(Message.class);
        verify(rabbit).send(eq(RabbitMQConfig.QUEUE), message.capture());
        WorkerDto received = new ObjectMapper().readValue(message.getValue().getBody(), WorkerDto.class);
        assertEquals(worker.process.id, received.process.id);
        assertEquals(worker.dispatchId, received.dispatchId);
        assertEquals(worker.workerType, received.workerType);
        assertEquals(worker.execDef, received.execDef);
    }
}
