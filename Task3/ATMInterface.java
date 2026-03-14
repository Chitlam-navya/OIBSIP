import java.util.*;

class ATM {
    private double balance = 10000;
    private List<String> transactionHistory = new ArrayList<>();

    public void deposit(double amount) {
        balance += amount;
        transactionHistory.add("Deposited: " + amount);
        System.out.println(amount + " deposited successfully.");
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            transactionHistory.add("Withdrawn: " + amount);
            System.out.println(amount + " withdrawn successfully.");
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public void transfer(double amount) {
        if (amount <= balance) {
            balance -= amount;
            transactionHistory.add("Transferred: " + amount);
            System.out.println(amount + " transferred successfully.");
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public void showTransactionHistory() {
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            System.out.println("Transaction History:");
            for (String transaction : transactionHistory) {
                System.out.println(transaction);
            }
        }
    }

    public double getBalance() {
        return balance;
    }
}

public class ATMInterface {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ATM atm = new ATM();

        // Login
        System.out.print("Enter User ID: ");
        int userId = sc.nextInt();

        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();

        if (userId == 1234 && pin == 1111) {
            System.out.println("\nLogin Successful!\n");

            int choice;
            do {
                System.out.println("----- ATM MENU -----");
                System.out.println("1. Transaction History");
                System.out.println("2. Withdraw");
                System.out.println("3. Deposit");
                System.out.println("4. Transfer");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");

                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        atm.showTransactionHistory();
                        break;

                    case 2:
                        System.out.print("Enter amount to withdraw: ");
                        atm.withdraw(sc.nextDouble());
                        break;

                    case 3:
                        System.out.print("Enter amount to deposit: ");
                        atm.deposit(sc.nextDouble());
                        break;

                    case 4:
                        System.out.print("Enter amount to transfer: ");
                        atm.transfer(sc.nextDouble());
                        break;

                    case 5:
                        System.out.println("Thank you for using ATM!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }
            } while (choice != 5);

        } else {
            System.out.println("Invalid User ID or PIN!");
        }

        sc.close();
    }
}