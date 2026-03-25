package com.training.annotation.config;

import com.training.annotation.bean.Student;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * PART B – Annotation Configuration
 * Java-based Spring Configuration class (replaces XML for annotation approach)
 *
 * @Configuration  → marks this class as a Spring config class
 * @ComponentScan  → tells Spring where to scan for @Component classes
 */
@Configuration
@ComponentScan(basePackages = "com.training.annotation")
public class AppConfig {

    /**
     * Bean 1: CONSTRUCTOR INJECTION via @Bean method
     * All four values passed directly through constructor call.
     */
    @Bean(name = "studentConstructorBean")
    public Student studentViaConstructor() {
        return new Student(2002, "Sneha Reddy",
                           "Machine Learning & AI", 4);
    }

    /**
     * Bean 2: SETTER INJECTION via @Bean method
     * Object created with constructor (mandatory fields),
     * then setter methods called for course and year.
     */
    @Bean(name = "studentSetterBean")
    public Student studentViaSetter() {
        Student s = new Student(2003, "Vikram Singh",
                                "DEFAULT_COURSE", 0);
        // Setter Injection
        s.setCourse("Cybersecurity Fundamentals");
        s.setYear(2);
        return s;
    }
}
