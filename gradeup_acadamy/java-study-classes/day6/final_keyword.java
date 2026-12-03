// The final keyword is used to restrict changes.

// It can be applied to:
// 1. Variables
// 2. Methods => A final method cannot be overridden in a subclass.
// 3. Classes => A final class cannot be extended.
// We commonly use final for constants.
// Naming convention for constants is often uppercase

class Parent {

    final void show() {
        System.out.println("Parent show");
    }
}

public class final_keyword {
    public static void main(String[] args) {

        final int MAX_USERS = 100;
        final double TAX_RATE = 0.18;
    }
}