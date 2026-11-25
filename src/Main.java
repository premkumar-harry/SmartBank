import model.*;
import payment.*;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String branch = (args.length > 0) ? args[0] : "MAIN BRANCH";
        BankAccount[] accounts = new BankAccount[50];
        int count = 0;


        // SCREEN 1: First Screen — Account Creation (KYC)
        while (count == 0) {
            System.out.println("\n+======================================+");
            System.out.printf("|   WELCOME TO SMART BANK (%-11s)|%n", branch);
            System.out.println("+======================================+");
            System.out.println("|  [1] Open a New Bank Account (KYC)   |");
            System.out.println("|  [2] Exit                            |");
            System.out.println("+======================================+");
            System.out.print("Select option: ");


            int choice = sc.nextInt();
            sc.nextLine();


            if (choice == 1) {
                accounts[count++] = openNewAccount(sc);
            } else if (choice == 2) {
                System.out.println("Goodbye!");
                return;
            } else {
                System.out.println(">> Invalid option. Press 1 to open an account.");
            }
        }


        // SCREEN 2: Main Banking Menu
        PaymentGateway upi = new UpiPayments();
        while (true) {
            System.out.println("\n+======================================+");
            System.out.println("|           SMART BANK MENU            |");
            System.out.println("+======================================+");
            System.out.println("|  [1] Deposit Money                   |");
            System.out.println("|  [2] Make UPI Payment                |");
            System.out.println("|  [3] View Profile & Closing Balance  |");
            System.out.println("|  [4] View Mini Statement             |");
            System.out.println("|  [5] Open Another Account            |");
            System.out.println("|  [6] Exit                            |");
            System.out.println("+======================================+");
            System.out.print("Select option: ");


            int choice = sc.nextInt();
            sc.nextLine();


            switch (choice) {
                case 1 -> {
                    BankAccount acc = askAndFindAccount(sc, accounts, count);
                    if (acc != null) {
                        System.out.print("Enter Deposit Amount: Rs. ");
                        double amt = sc.nextDouble();
                        sc.nextLine();
                        acc.deposit(amt);
                    }
                }
                case 2 -> {
                    BankAccount acc = askAndFindAccount(sc, accounts, count);
                    if (acc != null) {
                        System.out.print("Enter Receiver UPI ID (e.g. shop@ybl): ");
                        String upiId = sc.nextLine();
                        System.out.print("Enter Amount to Pay: Rs. ");
                        double amt = sc.nextDouble();
                        sc.nextLine();
                        upi.pay(acc, upiId, amt);
                    }
                }
                case 3 -> {
                    BankAccount acc = askAndFindAccount(sc, accounts, count);
                    if (acc != null) acc.displayReceipt("ACCOUNT SUMMARY");
                }
                case 4 -> {
                    BankAccount acc = askAndFindAccount(sc, accounts, count);
                    if (acc != null) acc.printHistory();
                }
                case 5 -> {
                    if (count < accounts.length) {
                        accounts[count++] = openNewAccount(sc);
                    } else {
                        System.out.println(">> Bank account storage full.");
                    }
                }
                case 6 -> {
                    System.out.println("Thank you for banking with Smart Bank!");
                    return;
                }
                default -> System.out.println(">> Invalid choice.");
            }
        }
    }


    private static BankAccount openNewAccount(Scanner sc) {
        System.out.println("\n--- NEW ACCOUNT KYC FORM ---");
        System.out.print("Full Name: ");
        String name = sc.nextLine();
        System.out.print("Occupation: ");
        String occupation = sc.nextLine();
        System.out.print("Phone Number: ");
        String phone = sc.nextLine();
        System.out.print("Address: ");
        String address = sc.nextLine();
        System.out.print("Annual Income: Rs. ");
        double income = sc.nextDouble();


        System.out.print("Account Type ([1] Savings / [2] Current): ");
        int type = sc.nextInt();
        System.out.print("Initial Deposit Amount: Rs. ");
        double deposit = sc.nextDouble();
        sc.nextLine();


        CustomerProfile profile = new CustomerProfile(name, occupation, phone, address, income);
        BankAccount acc = (type == 2)
                ? new CurrentAccount(profile, deposit)
                : new SavingsAccount(profile, deposit);


        acc.displayReceipt("ACCOUNT OPENED SUCCESSFULLY");
        return acc;
    }


    private static BankAccount askAndFindAccount(Scanner sc, BankAccount[] accounts, int count) {
        System.out.print("Enter Account Number (e.g. ACC1001): ");
        String accNo = sc.nextLine().trim();
        for (int i = 0; i < count; i++) {
            if (accounts[i].getAccountNumber().equalsIgnoreCase(accNo)) {
                return accounts[i];
            }
        }
        System.out.println(">> Account not found: " + accNo);
        return null;
    }
}