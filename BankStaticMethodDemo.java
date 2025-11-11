class BankAccount {
    private int accno;
    private String accType;
    private double balance;
    private static double interestRate;

    static {
        interestRate = 4.5;
    }

    public BankAccount(int accno, String accType, double balance) {
        this.accno = accno;
        this.accType = accType;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= balance) balance -= amount;
        else System.out.println("Insufficient Balance!");
    }

    public static double calculateInterest(double balance) {
        return (balance * interestRate) / 100;
    }

    public void display() {
        double interest = calculateInterest(balance);
        System.out.println("Acc No: " + accno + ", Type: " + accType + ", Balance: " + balance + ", Interest Earned: " + interest);
    }
}

public class BankStaticMethodDemo {
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount(201, "Savings", 8000);
        b1.display();

        BankAccount b2 = new BankAccount(202, "Current", 3000);
        b2.deposit(2000);
        b2.display();
    }
}
