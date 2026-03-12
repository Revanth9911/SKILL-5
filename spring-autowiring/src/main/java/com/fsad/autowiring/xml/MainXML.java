package com.fsad.autowiring.xml;

import com.fsad.autowiring.model.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * MainXML – Task 5a & 6 & 7
 *
 * Loads the Spring IoC container using applicationContext.xml,
 * retrieves the Student bean, and prints all details including the
 * auto-injected Certification object.
 *
 * RUN IN STS:
 *   Right-click → Run As → Java Application
 */
public class MainXML {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║    Spring @Autowired – XML Config         ║");
        System.out.println("╚══════════════════════════════════════════╝\n");

        // Step 6 – Load IoC container from XML
        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        // Step 7 – Retrieve Student bean (Certification is auto-wired inside)
        Student student = context.getBean(Student.class);

        System.out.println("Bean retrieved successfully!\n");
        System.out.println(student);

        ((ClassPathXmlApplicationContext) context).close();
    }
}
