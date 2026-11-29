public class oops {
    public static void main(String[] args) {
        // Student s1 = new Student();

        // s1.name = "Rahul";
        // s1.age = 22;
        // s1.rollNumber = 101;

        // System.out.println(s1.name);
        // System.out.println(s1.age);
        // System.out.println(s1.rollNumber);

        // s1.study();

        // StudentWithConstructor s2 = new StudentWithConstructor();

        // System.out.println(s2.name);
        // System.out.println(s2.age);

        StudentWithParameterizedConstructor s3 = new StudentWithParameterizedConstructor("Riya", 23);
        System.out.println(s3.name);
        System.out.println(s3.age);

    }
}

class Student {

    String name;
    int age;
    int rollNumber;

    void study() {
        System.out.println("Student is studying");
    }
}

class StudentWithConstructor {

    String name;
    int age;

    // Note: Java provides a no-argument default constructor automatically only if
    // you have not declared any constructor. If you declare your own constructor,
    // Java no longer automatically adds that default constructor.
    // StudentWithConstructor → constructor name; must match the class name.
    StudentWithConstructor() {
        name = "Unknown";
        age = 0;
    }

}

class StudentWithParameterizedConstructor {
    String name;
    int age;

    StudentWithParameterizedConstructor(String sname, int sage) {

        // name = sname;
        // age = sage;
        // The this keyword
        this.name = sname;
        this.age = sage;
    }
}