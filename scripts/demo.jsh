import edu.university.*;
import java.time.LocalDate;
import java.util.List;

Institute institute = new Institute("Кафедра программирования", "Университетская, 1");
Person dean = new Person("DEMO-001", "Алёна Ёлкина", "dean@example.invalid");
Person person = new Person("DEMO-002", "Лев Сёмин", "science@example.invalid");
Project project = new Project("Цифровой университет Ω", LocalDate.of(2026, 1, 1), LocalDate.of(2027, 6, 30));
Participation participation = new Participation(project, 120);
Research research = new Research(person, "Информационные системы", List.of(institute), List.of(participation));
Research colleague = new Research(dean, "Моделирование", List.of(institute), List.of());
Course course = new Course("CS-010", "UML-моделирование", 4, research);
Faculty faculty = new Faculty("Компьютерные науки", dean, List.of(institute));
University university = new University("Учебный университет Ω", List.of(faculty), List.of(research, colleague), List.of(course));
System.out.println(university.render());
/exit
