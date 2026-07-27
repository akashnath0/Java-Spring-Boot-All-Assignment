package org.example.assignment;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @GetMapping("/info")
    public String Info() {
        return "Name : Akash Chandra Nath <br>" +
                "The name of this course is Spring Boot Development. <br>" +
                "The Current date : Nove 29, 2010 <br>" +
                "Hello, fellow developers!";
    }

    @GetMapping("/goal")
    public String Goal() {
        return "My goal is to learn how to build production-ready APIs";
    }

    @GetMapping("/learning-summary")
    public String LearningSummary() {
        return "In Module 1, I learned how to install the Java JDK, set up IntelliJ IDEA, "
                + "create a Spring Boot project using Spring Initializr, understand the project "
                + "structure, use Maven dependencies, and create a basic REST API using @RestController and @GetMapping.";
    }

    @GetMapping("/review")
    public String Review() {
        return "Java/Spring Projects Created: 1<br><br>"
                + "Review: The previous project helped me understand the basics of Spring Boot, "
                + "REST controllers, and project setup. It was easy to follow and practical.<br><br>"
                + "Suggestion: More hands-on exercises and examples involving multiple endpoints, "
                + "request parameters, and database integration would make the learning experience even better.";
    }
}
