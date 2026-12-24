package com.example.configurations;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
@EnableConfigurationProperties({AppProperties.class, TestProperties.class})
public class ConfigurationsApplication {

	private static final Logger log = LoggerFactory.getLogger(ConfigurationsApplication.class);

    public static void main(String[] args) {
        ConfigurableApplicationContext applicationContext = SpringApplication.run(ConfigurationsApplication.class, args);
        AppService appService = applicationContext.getBean(AppService.class);
        log.info(appService.getAppProperties().toString());

        TestService testService = applicationContext.getBean(TestService.class);
        log.info(testService.getTestProperties().toString());
    }

}
