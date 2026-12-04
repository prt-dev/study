public class CustomException {

    public static void main(String[] args) {

        Course course = new Course();

        try {
            course.enroll();
        } catch (CourseFullException e) {
            System.out.println(e.getMessage());
        }
    }
}

class CourseFullException extends Exception {
    // CustomException is a user-defined exception class.
    CourseFullException(String message) {
        super(message);
    }
}

class Course {

    int capacity = 2;
    int enrolled = 2;

    void enroll() throws CourseFullException {
        // throws is used in a method declaration to indicate that the method may pass
        // an exception to its caller.

        if (enrolled >= capacity) {
            throw new CourseFullException("Course is full");
        }

        enrolled++;
        System.out.println("Student enrolled");
    }
}