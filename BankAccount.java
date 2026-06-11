public class BankAccount {

    // Attributes (all private)
    private String accountNumber;
    private double balance;
    private String dateOpened;

    // Constructor
    public BankAccount(String accountNumber, double balance, String dateOpened) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.dateOpened = dateOpened;
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public String getDateOpened() {
        return dateOpened;
    }

    // Deposit
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    // Withdraw
    public boolean withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }

    // Equals
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        BankAccount other = (BankAccount) obj;
        return accountNumber.equals(other.accountNumber);
    }

    // toString
    @Override
    public String toString() {
        return "Account: " + accountNumber + ", Balance: $" + balance + ", Opened: " + dateOpened;
    }
}
