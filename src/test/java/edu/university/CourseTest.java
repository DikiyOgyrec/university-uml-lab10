package edu.university;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

final class CourseTest {
    @Test
    void renders_the_supplied_name() {
        String name = "Название Ё-" + UUID.randomUUID();
        assertThat("The object failed to render the supplied name", new Course("C-" + UUID.randomUUID(), name, 3, new Research(new Person("S-Ω", "Лев", "demo@example.invalid"), "ИИ", List.of(new Institute("Кафедра", "Адрес")), List.of())).render(), containsString(name));
    }
}
