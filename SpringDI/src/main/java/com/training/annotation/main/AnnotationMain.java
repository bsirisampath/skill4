package com.training.annotation.main;

import com.training.annotation.bean.Student;
import com.training.annotation.config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * PART B – Annotation Configuration
 * Main class to load the Spring IoC container using Java Annotations
 */
public class AnnotationMain {

    public static void main(String[] args) {

        System.out.println("\n▶  Loading Spring IoC Container (Annotation Config)...");

        // Load the Spring container using Java-based config class
        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        // ── @Value / @Component Injection ────────────────────────────────
        System.out.println("\n[1] @COMPONENT + @VALUE INJECTION:");
        Student s1 = (Student) context.getBean("studentAnnotation");
        System.out.println(s1);

        // ── Constructor Injection via @Bean ───────────────────────────────
        System.out.println("\n[2] CONSTRUCTOR INJECTION (@Bean method):");
        Student s2 = (Student) context.getBean("studentConstructorBean");
        System.out.println(s2);

        // ── Setter Injection via @Bean ────────────────────────────────────
        System.out.println("\n[3] SETTER INJECTION (@Bean method):");
        Student s3 = (Student) context.getBean("studentSetterBean");
        System.out.println(s3);

        // Close context
        ((AnnotationConfigApplicationContext) context).close();
        System.out.println("\n✅  Annotation Configuration Demo Completed!");
    }
}
