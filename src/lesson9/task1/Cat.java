package lesson9.task1;

import org.w3c.dom.ls.LSOutput;

public class Cat extends Animal {

    public Cat(String name) {
        super(name);
    }

    public void makeSound() {
        System.out.println("Meow");
    }
}
