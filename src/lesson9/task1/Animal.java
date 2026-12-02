package lesson9.task1;

public abstract class Animal {

    private String name;

    public Animal(String name) {
        this.name = name;
    }

    public void printName() {
        System.out.println("Name: " + name);
    }

    public abstract void makeSound();
}
