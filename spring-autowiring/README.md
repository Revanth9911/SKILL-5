# FSAD Skill-5 – Spring Autowiring with @Autowired
**Course:** 24SDCS02 / 24SDCS02E / 24SDCS02P / 24SDCS02L  
**Topic:** Spring Autowiring using @Autowired, @Component, @ComponentScan

---

## Project Structure

```
spring-autowiring/
├── pom.xml
├── README.md
└── src/main/
    ├── java/com/fsad/autowiring/
    │   ├── model/
    │   │   ├── Certification.java      ← Task 1 – @Component
    │   │   └── Student.java            ← Task 2,3,4 – @Component + @Autowired
    │   ├── config/
    │   │   └── AppConfig.java          ← Task 5b – @Configuration + @ComponentScan
    │   ├── xml/
    │   │   └── MainXML.java            ← Task 5a main class (XML config)
    │   └── MainAnnotation.java         ← Task 5b main class (Annotation config)
    └── resources/
        └── applicationContext.xml      ← Task 5a – XML component-scan config
```

---

## Three @Autowired Styles (in Student.java)

| Style | Annotation Location | Notes |
|---|---|---|
| **Field Injection** | On the field directly | Simplest; active by default in this project |
| **Setter Injection** | On the setter method | Flexible; allows re-injection |
| **Constructor Injection** | On the constructor | Recommended; supports immutability |

To switch styles, open `Student.java` and uncomment the desired style block.

---

## How to Run in STS

1. **File → Import → Maven → Existing Maven Projects** → select this folder
2. Wait for Maven to download dependencies
3. To run **XML config**: right-click `MainXML.java` → **Run As → Java Application**
4. To run **Annotation config**: right-click `MainAnnotation.java` → **Run As → Java Application**

---

## Expected Output

```
╔══════════════════════════════════════════╗
║  Spring @Autowired – Annotation Config    ║
╚══════════════════════════════════════════╝

Bean retrieved successfully!

╔══════════════════════════════════════════╗
║         Student Information               ║
╠══════════════════════════════════════════╣
  ID      : 1001
  Name    : Arjun Sharma
  Gender  : Male
  Certification :
    Certification {
      ID              : 101
      Name            : AWS Certified Cloud Practitioner
      Date Completed  : 2024-11-15
    }
╚══════════════════════════════════════════╝
```

---

## Push to GitHub

```bash
cd spring-autowiring
git init
git add .
git commit -m "FSAD Skill-5: Spring Autowiring with @Autowired"
git remote add origin https://github.com/<your-username>/spring-autowiring.git
git branch -M main
git push -u origin main
```

---

## Viva Questions & Answers

**Q1. What is autowiring in Spring?**  
Autowiring is a Spring feature where the IoC container automatically resolves and injects bean dependencies without the developer explicitly writing injection code. Spring looks at the types (or names) of required dependencies and wires matching beans automatically.

**Q2. What is the purpose of the @Autowired annotation?**  
`@Autowired` instructs the Spring IoC container to inject a matching bean at the annotated field, setter method, or constructor. It removes the need to use `new` keyword or manually configure `<property>` tags in XML for dependencies.

**Q3. How does Spring choose which bean to inject?**  
Spring first matches by **type** — it looks for a bean whose type matches the dependency. If exactly one match is found, it is injected. If multiple matches exist, Spring then tries to match by **name** (field name vs bean name). `@Qualifier` can be used to explicitly specify which bean to inject when there are multiple candidates.

**Q4. What is component scanning in Spring?**  
Component scanning is the process by which Spring automatically detects classes annotated with `@Component` (or stereotypes like `@Service`, `@Repository`, `@Controller`) within a specified package and registers them as beans in the IoC container. It is enabled via `<context:component-scan>` in XML or `@ComponentScan` in Java config.

**Q5. What happens if more than one bean matches the dependency type?**  
Spring throws a `NoUniqueBeanDefinitionException`. To resolve this:
- Use `@Qualifier("beanName")` alongside `@Autowired` to specify the exact bean
- Use `@Primary` on the preferred bean class to make it the default choice
- Rename the field/parameter to match one of the bean names (name-based matching)
