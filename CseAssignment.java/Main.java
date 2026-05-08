class Account {

    double balance;
    int rateOfInterest;

    Account(double balance, int rateOfInterest) {
        this.balance = balance;
        this.rateOfInterest = rateOfInterest;
    }

    double get_balance() {
        return balance;
    }

    void addInterest() {
        balance = balance + (balance * rateOfInterest / 100);
    }

    void get_details() {
        System.out.println("Balance: " + balance);
        System.out.println("Rate of Interest: " + rateOfInterest + "%");
    }
}

class Savings extends Account {

    Savings(double balance, int rateOfInterest) {
        super(balance, rateOfInterest);
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println(amount + " Withdraw Successful");
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    void deposit(double amount) {
        balance = balance + amount;
        System.out.println(amount + " Deposited");
    }

    @Override
    void get_details() {
        System.out.println("=== Savings Account ===");
        super.get_details();
    }
}

class Credit extends Account {

    Credit(double balance, int rateOfInterest) {
        super(balance, rateOfInterest);
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println(amount + " Withdraw Successful");
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    void deposit(double amount) {
        balance = balance + amount;
        System.out.println(amount + " Deposited");
    }

    @Override
    void get_details() {
        System.out.println("=== Credit Account ===");
        super.get_details();
    }
}

public class Main {

    public static void main(String[] args) {

        Savings s1 = new Savings(10000, 5);
        s1.deposit(2000);
        s1.withdraw(3000);
        s1.addInterest();
        s1.get_details();

        System.out.println();

        Credit c1 = new Credit(20000, 10);
        c1.deposit(5000);
        c1.withdraw(4000);
        c1.addInterest();
        c1.get_details();
    }
}