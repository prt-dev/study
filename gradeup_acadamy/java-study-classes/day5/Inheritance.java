
class Animal {

    void eat() {
        System.out.println("Animal is eating");
    }

    void sleep() {
        System.out.println("Animal is sleeping");
    }

    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {

    void bark() {
        System.out.println("Dog is barking");
    }
    // Method overriding

    @Override
    // @Override is an annotation. It tells the compiler that this method is
    // overriding a method in the superclass.
    // override is optional but, Without @Override, writing public void sound()
    // (lowercase s) creates a brand-new method instead of overriding the parent's
    // method. The code compiles without errors, but polymorphism fails at runtime
    void sound() {
        System.out.println("Dog barks");
    }

}

public class Inheritance {

    public static void main(String[] args) {

        Dog dog = new Dog();

        dog.eat();
        dog.sleep();
        dog.bark();
        dog.sound();
    }
}