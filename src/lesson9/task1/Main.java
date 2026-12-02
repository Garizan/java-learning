package lesson9.task1;

public class Main {

    public static void main(String[] args) {
        Animal[] animals = new Animal[] {
                new Cat("Whiskers"),
                new Dog("Buddy")
        };
        for (Animal animal : animals) {
            animal.printName();
            animal.makeSound();
            System.out.println();
        }
    }
}
