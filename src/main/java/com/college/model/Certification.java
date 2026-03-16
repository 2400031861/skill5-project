package com.college.model;

import org.springframework.stereotype.Component;

@Component
public class Certification {
    private int id = 101;
    private String name = "Java Spring Boot";
    private String dateOfCompletion = "16-Mar-2026";

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getDateOfCompletion() { return dateOfCompletion; }

    @Override
    public String toString() {
        return "Certification [id=" + id + ", name=" + name + ", dateOfCompletion=" + dateOfCompletion + "]";
    }
}