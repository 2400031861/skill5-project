package com.college.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import com.college.config.AppConfig;
import com.college.model.Student;

public class AppMain {
    public static void main(String[] args) {
        // Load Spring context
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        // Get Student bean
        Student student = context.getBean(Student.class);

        // Print Student details along with Certification
        System.out.println(student);
    }
}