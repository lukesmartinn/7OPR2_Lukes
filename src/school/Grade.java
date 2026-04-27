package school;

import java.time.LocalDateTime;

public class Grade {
    private int value;
    private LocalDateTime date;
    private Lecturer lecturer;

    public Grade(int value, Lecturer lecturer) {
        this.value = value;
        this.lecturer = lecturer;
        this.date = LocalDateTime.now();
    }

    public int getValue() {
        return value;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public Lecturer getLecturer() {
        return lecturer;
    }
}
