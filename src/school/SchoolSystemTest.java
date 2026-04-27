package school;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SchoolSystemTest {
    private SchoolSystem system;
    private Student student;
    private Course course;
    private Lecturer lecturer;

    @BeforeEach
    public void setUp() {
        system = new SchoolSystem();
        student = new Student("S123");
        course = new Course("C1", "Java Programming");
        lecturer = new Lecturer("Dr. Smith");

        system.getStudents().add(student);
        system.getCourses().add(course);
    }

    @Test
    public void testAddGradeSuccessfully() throws DuplicateGradeException {
        system.addGrade(student, course, 1, lecturer);
        Grade grade = system.getGrade(student, course);

        assertNotNull(grade);
        assertEquals(1, grade.getValue());
        assertEquals(lecturer, grade.getLecturer());
        assertNotNull(grade.getDate());
    }

    @Test
    public void testAddDuplicateGradeThrowsException() throws DuplicateGradeException {
        system.addGrade(student, course, 1, lecturer);

        DuplicateGradeException exception = assertThrows(DuplicateGradeException.class, () -> {
            system.addGrade(student, course, 2, lecturer);
        });

        assertEquals("Student already has a grade for this course.", exception.getMessage());
    }
}
