import java.util.ArrayList;
import java.util.Scanner;

class ATM {
    private int pin = 1234;
    private double balance = 5000;
    private ArrayList<String> history = new ArrayList<>();

    Scanner sc = new Scanner(System.in);

    public void start() {
        System.out.print("Enter PIN: ");
        int enteredPin = sc.nextInt();

        if (enteredPin == pin) {
            System.out.println("Login Successful!\n");
            menu();
        } else {
            System.out.println("Invalid PIN!");
        }
    }

    private void menu() {
        while (true) {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    showHistory();
                    break;
                case 5:
                    System.out.println("Thank you for using ATM!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void checkBalance() {
        System.out.println("Current Balance: " + balance);
        history.add("Checked balance: " + balance);
    }

    private void deposit() {
        System.out.print("Enter amount to deposit: ");
        double amount = sc.nextDouble();

        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited successfully!");
            history.add("Deposited: " + amount);
        } else {
            System.out.println("Invalid amount!");
        }
    }

    private void withdraw() {
        System.out.print("Enter amount to withdraw: ");
        double amount = sc.nextDouble();

        if (amount <= balance) {
            balance -= amount;
            System.out.println("Please collect your cash!");
            history.add("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    private void showHistory() {
        System.out.println("\n--- Transaction History ---");
        if (history.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (String record : history) {
                System.out.println(record);
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        ATM atm = new ATM();
        atm.start();
    }
}
