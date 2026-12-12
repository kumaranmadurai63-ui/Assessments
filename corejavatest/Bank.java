package corejavatest;


class Bank {

    int accountNumber;
    String holderName;
    double balance;

    Bank(int accountNumber, String holderName, double balance) {

        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    void deposit(double amount) {

        balance = balance + amount;
    }

    void displayBalance() {

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }

    public static void main(String[] args) {
    	// TODO Auto-generated method stub

        Bank bank = new Bank(101, "kumaran", 5000);

        bank.deposit(2000);

        bank.displayBalance();
    }
}