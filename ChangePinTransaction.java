import java.util.Scanner;

public class ChangePinTransaction extends Transaction {
    public ChangePinTransaction(Account account) { super(account); }

    @Override
    public void execute() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter old PIN: ");
        int oldPin = sc.nextInt();
        if (oldPin == account.getPin()) {
            System.out.print("Enter new PIN: ");
            int newPin = sc.nextInt();
            account.setPin(newPin);
            System.out.println("PIN updated successfully!");
        } else {
            System.out.println("Incorrect old PIN.");
        }
    }
}
