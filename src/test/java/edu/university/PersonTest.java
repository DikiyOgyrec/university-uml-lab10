package edu.university;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

final class PersonTest {
    @Test
    void renders_the_supplied_name() {
        String name = "Название Ё-" + UUID.randomUUID();
        assertThat("The object failed to render the supplied name", new Person("P-" + UUID.randomUUID(), name, "demo@example.invalid").render(), containsString(name));
    }
}
