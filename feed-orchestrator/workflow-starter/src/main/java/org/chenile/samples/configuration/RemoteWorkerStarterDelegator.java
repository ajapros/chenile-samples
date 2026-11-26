package org.chenile.samples.configuration;

import org.chenile.orchestrator.process.WorkerStarter;
import org.chenile.orchestrator.process.model.WorkerDto;

public class RemoteWorkerStarterDelegator implements WorkerStarter {
    private final MasterAmqProducer producer;

    public RemoteWorkerStarterDelegator(MasterAmqProducer producer) {
        this.producer = producer;
    }

    @Override
    public void start(WorkerDto worker) {
        try {
            producer.sendMessage(worker);
        } catch (Exception failure) {
            throw new IllegalStateException("Cannot publish process worker", failure);
        }
    }
}
