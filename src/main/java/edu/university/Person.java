package edu.university;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public final class Person implements Printable {
    private final String code;
    private final String name;
    private final String email;

    public Person(String code, String name, String email) {
        this.code = code;
        this.name = name;
        this.email = email;
    }

    @Override
    public String render() {
        return this.name + " [" + this.code + "] <" + this.email + ">";
    }
}
