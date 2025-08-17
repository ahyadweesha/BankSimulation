package com.company;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {
            System.out.println("\n===== Bank Menu =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Account Number: ");
                    String accNum = sc.nextLine();
                    System.out.print("Enter Holder Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Initial Balance: ");
                    double initBal = sc.nextDouble();
                    bank.createAccount(accNum, name, initBal);
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    accNum = sc.nextLine();
                    Account acc1 = bank.getAccount(accNum);
                    if (acc1 != null) {
                        System.out.print("Enter deposit amount: ");
                        double amt = sc.nextDouble();
                        acc1.deposit(amt);
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    accNum = sc.nextLine();
                    Account acc2 = bank.getAccount(accNum);
                    if (acc2 != null) {
                        System.out.print("Enter withdrawal amount: ");
                        double amt = sc.nextDouble();
                        acc2.withdraw(amt);
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    accNum = sc.nextLine();
                    Account acc3 = bank.getAccount(accNum);
                    if (acc3 != null) {
                        System.out.println("Current Balance: " + acc3.getBalance());
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter Account Number: ");
                    accNum = sc.nextLine();
                    Account acc4 = bank.getAccount(accNum);
                    if (acc4 != null) {
                        acc4.printTransactionHistory();
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 6:
                    System.out.println("Thank you for using the Bank System. Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
