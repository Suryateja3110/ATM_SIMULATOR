import java.util.Scanner;

public class WithdrawTransaction extends Transaction {
    public WithdrawTransaction(Account account) { super(account); }

    @Override
    public void execute() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter amount: ");
        double amt = sc.nextDouble();
        if (account.withdraw(amt)) {
            System.out.println("Withdraw successful. Remaining Balance: " + account.getBalance());
        } else {
            System.out.println("Insufficient funds!");
        }
    }
}
