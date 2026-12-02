package lesson8;

public class Dog extends Animal {

    private String breed;

    public Dog(String name, String breed) {
        super(name);
        this.breed = breed;
    }

    @Override
    public void makeSound() {
        System.out.println("Woof!");
    }

    public void printInfo() {
        System.out.println("Name: " + getName() + ", Breed: " + breed);
    }
}
