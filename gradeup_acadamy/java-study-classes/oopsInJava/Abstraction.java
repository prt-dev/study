
// Abstraction means showing essential functionality while hiding unnecessary implementation details.
// In Java, abstraction can be achieved using:
// 1. Abstract classes
// 2. Interfaces

// An abstract class is a class declared with the abstract keyword.
// It can contain:
// - Abstract methods (methods without implementation)
// - Normal methods (methods with implementation)
// - Variables
// - Constructors

// we can't create an object of an abstract class

public class Abstraction {
    public static void main(String[] args) {
        Dog dog = new Dog();

        dog.sound();
        dog.sleep();
    }
}

abstract class Animal {

    abstract void sound();

    void sleep() {
        System.out.println("Animal is sleeping");
    }
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}