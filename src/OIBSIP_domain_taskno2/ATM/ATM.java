package OIBSIP_domain_taskno2.ATM;

import OIBSIP_domain_taskno2.ATM.ATMMenu;
import OIBSIP_domain_taskno2.ATM.Bank;

import java.util.List;
import java.util.Scanner;

class ATM {
    private Bank bank;
    private Scanner scanner;
    private Account currentAccount;

    public ATM(Bank bank) {
        this.bank = bank;
        this.scanner = new Scanner(System.in);
    }

    public boolean login() {
        System.out.print("Enter User ID: ");
        String userId = scanner.nextLine();
        Account acc = bank.getAccount(userId);
        if (acc == null) {
            System.out.println("User not found.");
            return false;
        }
        System.out.print("Enter PIN: ");
        String pin = scanner.nextLine();
        if (acc.authenticate(pin)) {
            currentAccount = acc;
            System.out.println("Login successful.");
            return true;
        } else {
            System.out.println("Incorrect PIN.");
            return false;
        }
    }

    public void operate() {
        boolean lock = true;
        while (lock) {
            ATMMenu.printMenu();
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    List<String> history = currentAccount.getTransactionHistory();
                    System.out.println("Transaction History:");
                    for (String entry : history)
                        System.out.println(entry);
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double wAmt = Double.parseDouble(scanner.nextLine());
                    if (currentAccount.withdraw(wAmt))
                        System.out.println("Withdraw successful. Balance: ₹" + currentAccount.getBalance());
                    else
                        System.out.println("Insufficient funds.");
                    break;
                case 3:
                    System.out.print("Enter amount to deposit: ");
                    double dAmt = Double.parseDouble(scanner.nextLine());
                    currentAccount.deposit(dAmt);
                    System.out.println("Deposit successful. Balance: ₹" + currentAccount.getBalance());
                    break;
                case 4:
                    System.out.print("Enter recipient User ID: ");
                    String targetId = scanner.nextLine();
                    Account targetAcc = bank.getAccount(targetId);
                    if (targetAcc == null) {
                        System.out.println("Recipient not found.");
                        break;
                    }
                    System.out.print("Enter amount to transfer: ");
                    double tAmt = Double.parseDouble(scanner.nextLine());
                    if (currentAccount.transfer(targetAcc, tAmt))
                        System.out.println("Transfer successful. Balance: ₹" + currentAccount.getBalance());
                    else
                        System.out.println("Insufficient funds.");
                    break;
                case 5:
                    System.out.println("Thank you for using the ATM.");
                    lock = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
