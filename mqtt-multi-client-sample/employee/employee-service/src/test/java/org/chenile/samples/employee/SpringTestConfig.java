package org.chenile.samples.employee;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.test.context.ActiveProfiles;


@Configuration
@PropertySource("classpath:org/chenile/samples/employee/TestService.properties")
@EntityScan({"org.chenile.service.registry.model", "org.chenile.samples.**.model"})
@EnableJpaRepositories({"org.chenile.service.registry.configuration.dao",
        "org.chenile.samples.**.configuration.dao"})
@SpringBootApplication(scanBasePackages = {  "org.chenile.configuration", "org.chenile.pubsub.configuration", "org.chenile.service.registry.configuration",
        "org.chenile.samples.**.configuration"
        })
@ActiveProfiles("unittest")
public class SpringTestConfig extends SpringBootServletInitializer{
}

