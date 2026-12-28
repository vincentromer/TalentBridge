package se.iths.talentbridge.model;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "students")
public class Student {
    @Id
    private String id;

    private String name;
    private String email;
    private String education;
    private List<String> skills;
    private String location;

    //Konstruktorn för att skapa en ny student
    public Student(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Student must have a name!");
        }
        this.name = name;
    }

    //region Getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getEducation() {
        return education;
    }

    public List<String> getSkills() {
        return skills;
    }

    public String getLocation() {
        return location;
    }

    //region Setters
    public void setEmail(String email) {
        this.email = email;
    }

    public void setEducation(String education) {
        this.education = education;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", education='" + education + '\'' +
                ", skills='" + skills + '\'' +
                ", location='" + location + '\'' +
                '}';
    }
}