package org.chenile.samples.service.commands;

import org.chenile.orchestrator.delegate.ProcessManagerClient;
import org.chenile.orchestrator.process.WorkerStarter;
import org.chenile.orchestrator.process.model.WorkerDto;
import org.chenile.orchestrator.process.model.Constants;
import org.chenile.orchestrator.process.model.Process;
import org.chenile.orchestrator.process.model.WorkerType;
import org.chenile.workflow.api.StateEntityService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Map;

public class FeedAggregator implements WorkerStarter {
    @Autowired
    ProcessManagerClient processManagerClient ;
    @Override
    public void start(WorkerDto worker) {
        Process process = worker.process;
        Map<String, String> execDef = worker.execDef;
        WorkerType workerType = worker.workerType;
        // Assert if the aggregator args are passed from def.json to this method
        if (!"aggregator_value".equals(execDef.get("aggregator_key")))
            throw new IllegalStateException("Missing aggregator configuration");
        processManagerClient.aggregationDone(process.getId(), null);

    }
}
