package com.training.xml.main;

import com.training.xml.bean.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * PART A – XML Configuration
 * Main class to load the Spring IoC container using XML
 */
public class XmlMain {

    public static void main(String[] args) {

        System.out.println("\n▶  Loading Spring IoC Container (XML Config)...");

        // Load the Spring container using XML configuration file
        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        // ── Constructor Injection ─────────────────────────────────────────
        System.out.println("\n[1] CONSTRUCTOR INJECTION:");
        Student s1 = (Student) context.getBean("studentConstructor");
        System.out.println(s1);

        // ── Setter Injection ──────────────────────────────────────────────
        System.out.println("\n[2] SETTER INJECTION:");
        Student s2 = (Student) context.getBean("studentSetter");
        System.out.println(s2);

        // Close context
        ((ClassPathXmlApplicationContext) context).close();
        System.out.println("\n✅  XML Configuration Demo Completed!");
    }
}
