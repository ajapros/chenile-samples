package org.chenile.samples.service.commands;

import org.chenile.orchestrator.delegate.ProcessManagerClient;
import org.chenile.orchestrator.process.WorkerStarter;
import org.chenile.orchestrator.process.model.WorkerDto;
import org.chenile.orchestrator.process.model.Constants;
import org.chenile.orchestrator.process.model.payload.DoneSuccessfullyPayload;
import org.chenile.orchestrator.process.model.Process;
import org.chenile.orchestrator.process.model.WorkerType;
import org.chenile.workflow.api.StateEntityService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Map;

public class ChunkExecutor implements WorkerStarter {
    @Autowired
    ProcessManagerClient processManagerClient ;
    @Override
    public void start(WorkerDto worker) {
        Process process = worker.process;
        Map<String, String> execDef = worker.execDef;
        WorkerType workerType = worker.workerType;
        // Assert if the executor args are passed from def.json to this method
        if (!"executor_value".equals(execDef.get("executor_key")))
            throw new IllegalStateException("Missing executor configuration");
        DoneSuccessfullyPayload payload = new DoneSuccessfullyPayload();
        processManagerClient.doneSuccessfully(process.getId(), payload);
    }
}
