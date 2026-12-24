package com.example.configuration.configuration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;

@Configuration
@PropertySource("classpath:redisConfig.properties")
public class RedisConfig {
    @Autowired
    private Environment env;

    @Override
    public String toString() {
        return "Username: " + env.getProperty("userRedis") + ", Password: " + env.getProperty("passwordRedis");
    }
}
