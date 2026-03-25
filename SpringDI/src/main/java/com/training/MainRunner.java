package com.training;

import com.training.xml.main.XmlMain;
import com.training.annotation.main.AnnotationMain;

/**
 * Combined entry point – runs BOTH XML and Annotation demos in sequence.
 * You can also run XmlMain.java or AnnotationMain.java individually.
 */
public class MainRunner {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("║   Spring DI – Constructor & Setter Injection     ║");
        System.out.println("║   Full Stack Application Development             ║");
        System.out.println("╚══════════════════════════════════════════════════╝");

        System.out.println("\n\n════════ PART A : XML CONFIGURATION ════════");
        XmlMain.main(args);

        System.out.println("\n\n════════ PART B : ANNOTATION CONFIGURATION ════════");
        AnnotationMain.main(args);

        System.out.println("\n\n╔══════════════════════════════════╗");
        System.out.println("║  All Demos Completed! ✅          ║");
        System.out.println("╚══════════════════════════════════╝");
    }
}
