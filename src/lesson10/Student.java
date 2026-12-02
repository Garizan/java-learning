package lesson10;

import java.util.Objects;

public class Student {

    private final int id;
    private String name;
    private String email;

    public Student(int id, String name, String email) {
        if (id < 0 || name == null || email == null) {
            throw  new IllegalArgumentException("Invalid input: id must be non-negative, name and email cannot be null");
        }

        this.id = id;
        this.name = name;
        this.email = email;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;

        if (o == null || getClass() != o.getClass()) return false;

        Student student = (Student) o;

        return Objects.equals(email, student.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(email);
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

}
