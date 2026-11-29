// Encapsulation means keeping data and the methods that operate on that data together, while controlling access to the internal state of an object.
// Getters and setters are used to access and update the private instance variables.
// whenever we create private instance, we need to provide getters and setters to access and update the private instance variables. and also we can apply some validation in the getter and setter method.



public class encapsulation {

    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        account.setBalance(5000);
        account.setBalance(-1000);

        System.out.println(account.getBalance());
    }
}

class BankAccount {

    private double balance;

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        }
    }

    public double getBalance() {
        return balance;
    }
}