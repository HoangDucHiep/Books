package com.example.configuration.configuration.commandLineRunners;

import com.example.configuration.configuration.models.User;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Set;

@Order(3)
@Component
public class MyCommandLineRunnerNo2 implements CommandLineRunner {
    protected final Logger logger = LoggerFactory.getLogger(getClass());

    @Override
    public void run(String... args) throws Exception {
        Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

        // User 1: Mật khẩu không hợp lệ
        User user1 = new User("sbip01", "sbip");
        Set<ConstraintViolation<User>> violations = validator.validate(user1);
        logger.error("Password for user1 does not adhere to the password policy");
        violations.forEach(violation -> logger.error("Violation details: [{}].", violation.getMessage()));

        // User 2: Mật khẩu hợp lệ
        User user2 = new User("sbip02", "Sbip01$4UDfg");
        violations = validator.validate(user2);
        if (violations.isEmpty()) {
            logger.info("Password for user2 adheres to the password policy");
        }

        // User 3: Vi phạm quy tắc lặp ký tự
        User user3 = new User("sbip03", "Sbip01$4UDfgggg");
        violations = validator.validate(user3);
        logger.error("Password for user3 violates maximum repetitive rule");
        violations.forEach(violation -> logger.error("Violation details: [{}].", violation.getMessage()));

        // User 4: Vi phạm quy tắc ký tự đặc biệt
        User user4 = new User("sbip04", "Sbip014UDfgggg");
        violations = validator.validate(user4);
        logger.error("Password for user4 violates special character rule");
        violations.forEach(violation -> logger.error("Violation details: [{}].", violation.getMessage()));
    }
}