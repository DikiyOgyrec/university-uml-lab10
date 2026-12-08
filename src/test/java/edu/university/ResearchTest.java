package edu.university;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

final class ResearchTest {
    @Test
    void renders_the_supplied_name() {
        String name = "Название Ё-" + UUID.randomUUID();
        assertThat("The object failed to render the supplied name", new Research(new Person("S-Ω", name, "demo@example.invalid"), "ИИ", List.of(new Institute("Кафедра", "Адрес")), List.of()).render(), containsString(name));
    }

    @Test
    void reports_the_absence_of_projects() {
        String name = "Сотрудник Ё-" + UUID.randomUUID();
        assertThat("The employee failed to report missing projects",
            new Research(new Person("S-Ω", name, "demo@example.invalid"), "ИИ", List.of(new Institute("Кафедра", "Адрес")), List.of()).render(), containsString("Проекты отсутствуют"));
    }

    @Test
    void renders_assigned_projects() {
        String name = "Проект Ω-" + UUID.randomUUID();
        assertThat("The employee failed to render the assigned project",
            new Research(new Person("S-Ω", "Лев", "demo@example.invalid"), "ИИ", List.of(new Institute("Кафедра", "Адрес")),
                List.of(new Participation(new Project(name, LocalDate.of(2026, 1, 1), LocalDate.of(2027, 1, 1)), 123))).render(), containsString(name));
    }

    @Test
    void renders_consistently_during_concurrent_reads() {
        String name = "Сотрудник Ω-" + UUID.randomUUID();
        Research research = new Research(new Person("S-Ω", name, "demo@example.invalid"), "ИИ", List.of(new Institute("Кафедра", "Адрес")), List.of());
        assertThat("Concurrent reads produced inconsistent employee details",
            java.util.stream.IntStream.range(0, 24).parallel().mapToObj(index -> research.render()).distinct().count(), is(1L));
    }
}
