public class BankAccount {
    private String accountNumber;
    private String type;      // e.g. "Savings", "Checking"
    private double balance;

    public BankAccount() {
        this("UNKNOWN", "Checking", 0.0);
    }

    public BankAccount(String accountNumber, String type, double balance) {
        this.accountNumber = accountNumber;
        this.type = type;
        setBalance(balance);
    }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public double getBalance() { return balance; }
    public void setBalance(double balance) {
        if (balance < 0) {
            System.out.println("Balance cannot be negative. Set to 0.");
            this.balance = 0;
        } else {
            this.balance = balance;
        }
    }

    public void deposit(double amount) {
        if (amount > 0) balance += amount;
        else System.out.println("Deposit amount must be positive.");
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        System.out.println("Withdrawal of " + amount + " from " + accountNumber + " failed.");
        return false;
    }

    public boolean transferTo(BankAccount other, double amount) {
        if (withdraw(amount)) {
            other.deposit(amount);
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "BankAccount{number='" + accountNumber + "', type='" + type + "', balance=" + balance + "}";
    }
}
