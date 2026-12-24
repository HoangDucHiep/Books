package com.example.configurations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TestService {

    private final TestProperties testProperties;

    @Autowired
    public TestService(TestProperties testProperties) {
        this.testProperties = testProperties;
    }

    public TestProperties getTestProperties() {
        return this.testProperties;
    }
}
