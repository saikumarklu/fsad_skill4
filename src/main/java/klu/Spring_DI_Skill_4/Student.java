package klu.Spring_DI_Skill_4;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {

    @Value("31373")
    private int studentId;

    @Value("saikumar")
    private String name;

    private String course;
    private int year;

    // Default constructor
    public Student() {
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCourse() {
        return course;
    }

    // Setter Injection
    @Value("B.Tech")
    public void setCourse(String course) {
        this.course = course;
    }

    public int getYear() {
        return year;
    }

    // Setter Injection
    @Value("2")
    public void setYear(int year) {
        this.year = year;
    }

    @Override
    public String toString() {
        return "Student [studentId=" + studentId +
                ", name=" + name +
                ", course=" + course +
                ", year=" + year + "]";
    }
}
