package lesson10;

public class User {

    private String email;

    public User(String email) {

        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email cannot be null or blank");
        }

        this.email = email;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) return true;

        if (obj == null || getClass() != obj.getClass()) return false;

        User user = (User) obj;

        return email.equals(user.email);
    }

    public int hashCode() {
        return email.hashCode();
    }
}