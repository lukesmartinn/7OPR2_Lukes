package school;

import java.util.Objects;

public class Student {
    private String studyNumber;

    public Student(String studyNumber) {
        this.studyNumber = studyNumber;
    }

    public String getStudyNumber() {
        return studyNumber;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(studyNumber, student.studyNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(studyNumber);
    }
}
