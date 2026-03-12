package com.fsad.autowiring;

import com.fsad.autowiring.config.AppConfig;
import com.fsad.autowiring.model.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * MainAnnotation – Task 5b & 6 & 7
 *
 * Loads the Spring IoC container using the Java-based AppConfig class,
 * retrieves the Student bean, and prints all details including the
 * auto-injected Certification object.
 *
 * RUN IN STS:
 *   Right-click → Run As → Java Application
 */
public class MainAnnotation {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║  Spring @Autowired – Annotation Config    ║");
        System.out.println("╚══════════════════════════════════════════╝\n");

        // Step 6 – Load IoC container via Java config class
        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        // Step 7 – Retrieve Student bean (Certification is auto-wired inside)
        Student student = context.getBean(Student.class);

        System.out.println("Bean retrieved successfully!\n");
        System.out.println(student);

        ((AnnotationConfigApplicationContext) context).close();
    }
}
