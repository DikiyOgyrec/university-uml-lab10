package edu.university;

import java.util.List;
import java.util.stream.Collectors;

public final class Research implements Printable {
    private final Person person;
    private final String field;
    private final List<Institute> institutes;
    private final List<Participation> participations;

    public Research(Person person, String field, List<Institute> institutes, List<Participation> participations) {
        this.person = person;
        this.field = field;
        this.institutes = List.copyOf(institutes);
        this.participations = List.copyOf(participations);
    }

    @Override
    public String render() {
        String identity = this.person.render();
        String projects = this.participations.isEmpty()
            ? "Проекты отсутствуют"
            : this.participations.stream().map(Participation::render).collect(Collectors.joining("\n"));
        return identity + "\nОбласть: " + this.field
            + "\nКафедры: " + this.institutes.stream().map(Institute::render).collect(Collectors.joining("; "))
            + "\n" + projects;
    }
}
