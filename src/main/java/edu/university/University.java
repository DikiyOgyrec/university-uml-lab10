package edu.university;

import java.util.List;
import java.util.stream.Collectors;

public final class University implements Printable {
    private final String name;
    private final List<Faculty> faculties;
    private final List<Research> employees;
    private final List<Course> courses;

    public University(String name, List<Faculty> faculties, List<Research> employees, List<Course> courses) {
        this.name = name;
        this.faculties = List.copyOf(faculties);
        this.employees = List.copyOf(employees);
        this.courses = List.copyOf(courses);
    }

    @Override
    public String render() {
        return this.name + "\n"
            + this.faculties.stream().map(Faculty::render).collect(Collectors.joining("\n"))
            + "\n--- Научно-педагогический состав ---\n"
            + this.employees.stream().map(Research::render).collect(Collectors.joining("\n\n"))
            + "\n--- Курсы ---\n"
            + this.courses.stream().map(Course::render).collect(Collectors.joining("\n"));
    }
}
