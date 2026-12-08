package edu.university;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public final class Course implements Printable {
    private final String code;
    private final String name;
    private final int hours;
    private final Research instructor;

    public Course(String code, String name, int hours, Research instructor) {
        this.code = code;
        this.name = name;
        this.hours = hours;
        this.instructor = instructor;
    }

    @Override
    public String render() {
        return this.name + " [" + this.code + "] — " + this.hours + " ч/нед";
    }
}
