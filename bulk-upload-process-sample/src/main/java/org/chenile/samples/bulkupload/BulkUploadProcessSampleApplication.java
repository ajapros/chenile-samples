package org.chenile.samples.bulkupload;

import org.chenile.configuration.process.JdbcProcessStarterConfiguration;
import org.chenile.orchestrator.process.configuration.ProcessConfiguration;
import org.chenile.orchestrator.process.configuration.ProcessOutboxConfiguration;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.Import;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {"org.chenile.configuration.core", "org.chenile.configuration.http",
        "org.chenile.configuration.utils", "org.chenile.configuration.workflow",
        "org.chenile.configuration.process", "org.chenile.samples.bulkupload"})
@EntityScan(basePackages = {"org.chenile.orchestrator.process.model",
        "org.chenile.orchestrator.process.configuration.model"})
@EnableJpaRepositories(basePackages = {"org.chenile.orchestrator.process.configuration.dao"})
@Import({ProcessConfiguration.class, ProcessOutboxConfiguration.class, JdbcProcessStarterConfiguration.class})
public class BulkUploadProcessSampleApplication {
	public static void main(String[] args) {
		SpringApplication.run(BulkUploadProcessSampleApplication.class, args);
	}
}
