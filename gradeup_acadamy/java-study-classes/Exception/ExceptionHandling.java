import java.io.FileReader;
import java.io.IOException;

public class ExceptionHandling {

    public static void main(String[] args) {

        // try {
        // int result = 10 / 0;
        // System.out.println(result);
        // } catch (ArithmeticException e) {
        // System.out.println("Cannot divide by zero");
        // }

        // try {

        // int[] numbers = { 10, 20, 30 };

        // System.out.println(numbers[5]);

        // } catch (ArithmeticException e) {
        // System.out.println("Arithmetic error");
        // } catch (ArrayIndexOutOfBoundsException e) {
        // System.out.println("Invalid array index");
        // } catch (Exception e) {
        // System.out.println("Something went wrong");
        // } finally {
        // System.out.println("Program completed");
        // }

        // BankAccount account = new BankAccount();

        // account.deposit(-500);

        System.out.println("Program completed");

        FileService service = new FileService();

        try {
            service.readFile();
        } catch (IOException e) {
            System.out.println("Unable to read file");
        }
    }
}

class BankAccount {

    void deposit(double amount) {

        if (amount <= 0) {
            // throw is used to explicitly throw an exception.
            // throw stops the further execution of the program
            // We use throw to enforce rules and validation.
            throw new IllegalArgumentException("Deposit must be positive");
        }

        System.out.println("Deposit successful");
    }
}

class FileService {

    void readFile() throws IOException {
        FileReader reader = new FileReader("data.txt");
    }
}