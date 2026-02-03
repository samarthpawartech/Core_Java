import java.util.Scanner;

class Account {
    int balance;

    Account(int b) {
        balance = b;
    }

    boolean isSufficient(int wb) {
        return balance >= wb;
    }

    void withdraw(int wb) {
        balance -= wb;
        System.out.println("Withdrawal amount: " + wb);
        System.out.println("Remaining balance: " + balance);
    }
}

class Customer implements Runnable {
    String name;
    Account acc;
    Scanner sc;

    Customer(String name, Account acc, Scanner sc) {
        this.name = name;
        this.acc = acc;
        this.sc = sc;
    }

    @Override
    public void run() {
        synchronized (sc) { // Synchronize input access to avoid collisions
            System.out.print(name + ", enter amount to withdraw: ");
            int wb = sc.nextInt();
            withdraw(wb);
        }
    }

    synchronized void withdraw(int wb) {
        if (acc.isSufficient(wb)) {
            acc.withdraw(wb);
        } else {
            System.out.println("Insufficient balance for " + name);
            System.out.println("Current balance is: " + acc.balance);
        }
    }
}

 class BankingAlgorithm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Only one Scanner instance

        Account sharedAccount = new Account(1000);

        Customer c1 = new Customer("PRASHANT", sharedAccount, sc);
        Customer c2 = new Customer("ASHWINI", sharedAccount, sc);

        Thread t1 = new Thread(c1);
        Thread t2 = new Thread(c2);

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        sc.close(); // Close scanner only after all input is done
    }
}
