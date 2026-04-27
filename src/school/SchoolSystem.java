package school;

import java.util.HashSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class SchoolSystem {
    private Set<Student> students = new HashSet<>();
    private Set<Course> courses = new HashSet<>();

    private Map<Student, Map<Course, Grade>> grades = new HashMap<>();

    public Set<Student> getStudents() {
        return students;
    }

    public void setStudents(Set<Student> students) {
        this.students = students;
    }

    public Set<Course> getCourses() {
        return courses;
    }

    public void setCourses(Set<Course> courses) {
        this.courses = courses;
    }

    public void addGrade(Student student, Course course, int value, Lecturer lecturer) throws DuplicateGradeException {
        grades.putIfAbsent(student, new HashMap<>());
        Map<Course, Grade> studentGrades = grades.get(student);

        if (studentGrades.containsKey(course)) {
            throw new DuplicateGradeException("Student already has a grade for this course.");
        }

        Grade grade = new Grade(value, lecturer);
        studentGrades.put(course, grade);
    }

    public Grade getGrade(Student student, Course course) {
        return grades.getOrDefault(student, new HashMap<>()).get(course);
    }
}
