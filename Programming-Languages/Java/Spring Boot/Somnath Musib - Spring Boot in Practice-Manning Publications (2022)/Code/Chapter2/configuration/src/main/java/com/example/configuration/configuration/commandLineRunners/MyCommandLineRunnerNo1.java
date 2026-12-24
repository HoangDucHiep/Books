package com.example.configuration.configuration.commandLineRunners;

import com.example.configuration.configuration.models.Course;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import jakarta.validation.Validator;
import java.util.Set;

@Order(3)
@Component
public class MyCommandLineRunnerNo1 implements CommandLineRunner {
    protected final Log logger = LogFactory.getLog(getClass());

    @Override
    public void run(String... args) throws Exception {
        Course course = new Course();
        course.setId(1L);
        course.setRating(0);

        Validator validator = Validation.buildDefaultValidatorFactory().getValidator();
        Set<ConstraintViolation<Course>> violations = validator.validate(course);

        violations.forEach(violation -> {logger.error(violation.getMessage());});

        logger.info("MyCommandLineRunner executed as a Spring Component No 3");


    }
}