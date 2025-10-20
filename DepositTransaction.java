import java.util.Scanner;

public class DepositTransaction extends Transaction {
    public DepositTransaction(Account account) { super(account); }

    @Override
    public void execute() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter amount: ");
        double amt = sc.nextDouble();
        account.deposit(amt);
        System.out.println("Deposit successful. New Balance: " + account.getBalance());
    }
}
