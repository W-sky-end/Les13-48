public class Bank {
    private int balance;

    public Bank(int initial) {
        if (initial < 0) throw new IllegalArgumentException("Initial balance < 0");
        this.balance = initial;
    }

    public int getBalance() { return balance; }

    public void deposit(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("Deposit must be > 0");
        balance += amount;
        System.out.println("Deposited: " + amount + " | Balance: " + balance);
    }

    public void cashOut(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be > 0");
        if (amount > balance) throw new InsufficientFundsException(
                "Insufficient funds: need " + amount + ", have " + balance);
        balance -= amount;
        System.out.println("Withdrawn: " + amount + " | Balance: " + balance);
    }

    public void checkBalance() {
        System.out.println("Balance: " + balance);
    }
}
