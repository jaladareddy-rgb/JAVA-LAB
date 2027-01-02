class BankAccount {

    private String accountHolder;
    private double balance;

    // Constructor
    BankAccount(String name, double balance) {
        this.accountHolder = name;

        if (balance >= 0) {
            this.balance = balance;
        } else {
            this.balance = 0;
        }
    }

    // Getter for balance
    public double getBalance() {
        return balance;
    }

    // Setter for balance
    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Balance cannot be negative");
        }
    }

    // Display account details
    void display() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }
}

public class BankAccountExample {
    public static void main(String[] args) {

        BankAccount b = new BankAccount("Srija", 5000);

        b.setBalance(3000);
        System.out.println("Test 1: " + b.getBalance());

        b.setBalance(-2000);
        System.out.println("Test 2: " + b.getBalance());

        b.setBalance(0);
        System.out.println("Test 3: " + b.getBalance());

        b.display();
    }
}