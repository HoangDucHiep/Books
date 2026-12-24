package com.example.configuration.configuration;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.core.annotation.Order;

import java.util.Properties;

@SpringBootApplication
@ConfigurationPropertiesScan
public class ConfigurationApplication /*implements CommandLineRunner*/ {

	private static final Logger log = LoggerFactory.getLogger(ConfigurationApplication.class);

	public static void main(String[] args) {


		Properties properties = new Properties();
		properties.setProperty("spring.config.on-not-found", "ignore");
		//properties.setProperty("server.port", "8083");

		SpringApplication application = new SpringApplication(ConfigurationApplication.class);
		application.setDefaultProperties(properties);
		ConfigurableApplicationContext applicationContext = application.run(args);

		DbConfiguration dbConfiguration = applicationContext.getBean(DbConfiguration.class);
		RedisConfig redisConfig = applicationContext.getBean(RedisConfig.class);

		log.info("DbConfiguration: {}", dbConfiguration.toString());
		log.info("RedisConfig: {}", redisConfig.toString());

	}

	/*@Override
	public void run(String... args) throws Exception {
		log.info("Course Tracker CommandLineRunner started...");
	}*/

	@Bean
	@Order(1)
	public CommandLineRunner commandLineRunner() {
		return args -> {
			log.info("Course Tracker CommandLineRunner started...");
			for (int i = 0; i < args.length; i++) {
				log.info("Arg {}: {}", i, args[i]);
			}
		};
	}


	@Bean
	@Order(2)
	public CommandLineRunner commandLineRunner2() {
		return args -> {
			log.info("Course Tracker CommandLineRunner no 2 started...");
			for (int i = 0; i < args.length; i++) {
				log.info("Arg {}: {}", i, args[i]);
			}
		};
	}
}
