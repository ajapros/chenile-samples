package org.chenile.samples.employeed;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication(scanBasePackages = { "org.chenile.samples.**.configuration",
		"org.chenile.configuration", "org.chenile.pubsub.configuration", "org.chenile.service.registry.configuration" })
@EntityScan({"org.chenile.samples.**.model", "org.chenile.service.registry.model"})
@EnableJpaRepositories(basePackages = {"org.chenile.samples.**.configuration.dao",
        "org.chenile.service.registry.configuration.dao"})
@EnableTransactionManagement
public class EmployeedApplication extends SpringBootServletInitializer {

	public static void main(String[] args) {
		SpringApplication.run(EmployeedApplication.class, args);
	}
}
