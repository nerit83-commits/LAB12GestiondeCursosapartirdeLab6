package com.example;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Course> courses = new ArrayList<>();

        // Crear cursos
        Course onlineCourse = new OnlineCourse("Java Basics", 40, "Coursera");
        Course onsiteCourse = new OnsiteCourse("Advanced Java", 60, "Room 101", 30);

        courses.add(onlineCourse);
        courses.add(onsiteCourse);

        // Mostrar información de todos los cursos
        for (Course course : courses) {
            course.showInformation();
        }
    }
}
