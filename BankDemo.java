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

    public void display() {
        System.out.println("Acc No: " + accno + ", Type: " + accType + ", Balance: " + balance + ", InterestRate: " + interestRate);
    }
}

public class BankDemo {
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount(101, "Savings", 5000);
        BankAccount b2 = new BankAccount(102, "Current", 2000);

        b1.deposit(1000);
        b2.withdraw(500);

        b1.display();
        b2.display();
    }
}
