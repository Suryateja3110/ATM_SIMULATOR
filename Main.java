import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ATM atm = new ATM();
        boolean exit = false;

        while (!exit) {
            System.out.println("\n===== ATM Menu =====");
            System.out.println("1. Insert Card (Login)");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Balance Check");
            System.out.println("5. Change PIN");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    if (atm.getCurrentAccount() != null) {
                        System.out.println("Already logged in as " + atm.getCurrentAccount().getOwnerName());
                        break;
                    }
                    System.out.print("Enter Account Number: ");
                    String accNo = sc.nextLine();
                    System.out.print("Enter PIN: ");
                    int pin = sc.nextInt();
                    if (atm.login(accNo, pin)) {
                        System.out.println("Login successful! Welcome " + atm.getCurrentAccount().getOwnerName());
                    } else {
                        System.out.println("Invalid account or PIN.");
                    }
                    break;

                case 2:
                    if (atm.getCurrentAccount() == null) {
                        System.out.println("Please login first.");
                    } else {
                        new WithdrawTransaction(atm.getCurrentAccount()).execute();
                    }
                    break;

                case 3:
                    if (atm.getCurrentAccount() == null) {
                        System.out.println("Please login first.");
                    } else {
                        new DepositTransaction(atm.getCurrentAccount()).execute();
                    }
                    break;

                case 4:
                    if (atm.getCurrentAccount() == null) {
                        System.out.println("Please login first.");
                    } else {
                        new BalanceCheckTransaction(atm.getCurrentAccount()).execute();
                    }
                    break;

                case 5:
                    if (atm.getCurrentAccount() == null) {
                        System.out.println("Please login first.");
                    } else {
                        new ChangePinTransaction(atm.getCurrentAccount()).execute();
                    }
                    break;

                case 6:
                    exit = true;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option!");
            }
        }
    }
}
