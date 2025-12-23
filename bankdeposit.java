class BankAccount {

    private String accountNumber;
    private double balance;

    BankAccount(String accNo) {
        accountNumber = accNo;
        balance = 0;
    }

    double getBalance() {
        return balance;
    }

    void deposit(double amount) {
        balance = balance + amount;
    }

    void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Not enough balance");
        } else {
            balance = balance - amount;
        }
    }

    void displayAccountInfo() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}
class Main {
    public static void main(String[] args) {

        BankAccount b = new BankAccount("101");

        b.deposit(1000);
        b.withdraw(300);
        b.displayAccountInfo();
    }
}
