package org.chenile.samples.configuration;

import org.chenile.orchestrator.process.config.reader.ProcessConfigurator;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ClientProcessConfiguration {
    @Bean
    public RemoteWorkerStarterDelegator remoteWorkerStarterDelegator(
            @Qualifier("processConfigurator") ProcessConfigurator processConfigurator,
            MasterAmqProducer producer) {
        processConfigurator.read("def.json");
        return new RemoteWorkerStarterDelegator(producer);
    }
}
