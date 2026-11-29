
/**
 * Polymorphism
 */

// Polymorphism means one interface or common type can represent different forms
// of behavior.
// In Java OOP, we commonly have two types:
// - Compile-time polymorphism → Method overloading
// - Runtime polymorphism → Method overriding and dynamic method dispatch

public class Polymorphism {

    public static void main(String[] args) {
        Animal a1 = new Dog();
        Animal a2 = new Cat();

        a1.sound();
        a2.sound();
    }
}

class Animal {

    void sound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {

    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}