package lesson7;

public class User {

    private String name;
    private String email;;
    private int age;

    public User(String name, String email, int age) {
        if (age < 18) {
            throw new IllegalArgumentException("Age cannot be less than 18");
        }
        if (email == null || !email.isBlank()) {
            throw new IllegalArgumentException("Email cannot be null");
        }
        this.name = name;
        this.email = email;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getAge() {
        return age;
    }

    public void setEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email cannot be null");
        }
        this.email = email;
    }

    public void setAge(int age) {
        if (age < 18) {
            throw  new IllegalArgumentException("Age cannot be less than 18");
        }
        this.age = age;
    }

    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", age=" + age +
                '}';
    }
}
