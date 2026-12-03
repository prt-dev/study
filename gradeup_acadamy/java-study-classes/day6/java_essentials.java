package day6;

// ==================
// Static
// ==================
// A static method cannot directly access a non-static instance variable.

// Invalid
// Because name belongs to a particular Student object, but show() belongs to
// the class. The static method doesn't know which student's name to use.
class Student {

    String name;

    // static void show() {
    // System.out.println(name); // Error
    // }
}

// Correct
class Student1 {

    String name;

    static void show(Student1 student) {
        System.out.println(student.name);
    }
}

public class java_essentials {
    public static void main(String[] args) {
        Student1 s1 = new Student1();
        s1.name = "Arnab";

        Student1.show(s1);
    }
}
