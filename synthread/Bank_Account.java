package synthread;

public class Bank_Account {

    int balance = 5000;

    synchronized void withdraw(int amount) {

        System.out.println(
            Thread.currentThread().getName()
            + " is trying to withdraw " + amount
        );

        if (balance >= amount) {

            System.out.println("Withdrawal in progress...");

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            balance = balance - amount;

            System.out.println("Withdrawal successful!");
            System.out.println("Remaining balance: " + balance);

        } else {

            System.out.println("Insufficient balance!");
        }
    }
    



    public static void main(String[] args) {

        Bank_Account bankaccount = new Bank_Account();

        Thread t1 = new Thread(() -> { bankaccount.withdraw(4000);  }, "Thread 1");

        Thread t2 = new Thread(() -> {bankaccount.withdraw(4000); }, "Thread 2");

        t1.start();
        t2.start();
    }
}
