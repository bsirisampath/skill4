# SpringDI – Spring Dependency Injection
## Constructor & Setter Injection | Full Stack Application Development

---

## Project Structure

```
SpringDI/
├── pom.xml
└── src/main/
    ├── java/com/training/
    │   ├── MainRunner.java                         ← Run both demos together
    │   ├── xml/
    │   │   ├── bean/Student.java                   ← POJO (XML part)
    │   │   └── main/XmlMain.java                   ← Loads XML container
    │   └── annotation/
    │       ├── bean/Student.java                   ← POJO with @Component
    │       ├── config/AppConfig.java               ← @Configuration class
    │       └── main/AnnotationMain.java            ← Loads Annotation container
    └── resources/
        └── applicationContext.xml                  ← Spring XML config
```

---

## How to Run

### In Eclipse:
1. Import → Maven → Existing Maven Projects
2. Right-click `MainRunner.java` → Run As → Java Application
   - OR run `XmlMain.java` / `AnnotationMain.java` separately

---

## Injection Types Covered

| Type | Config | Bean ID |
|------|--------|---------|
| Constructor Injection | XML | `studentConstructor` |
| Setter Injection | XML | `studentSetter` |
| @Value / @Component | Annotation | `studentAnnotation` |
| Constructor via @Bean | Annotation | `studentConstructorBean` |
| Setter via @Bean | Annotation | `studentSetterBean` |

---
*FSAD Workbook | Spring Core DI Skill*
