package edu.university;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

final class InstituteTest {
    @Test
    void renders_the_supplied_name() {
        String name = "Название Ё-" + UUID.randomUUID();
        assertThat("The object failed to render the supplied name", new Institute(name, "Адрес Ω").render(), containsString(name));
    }
}
