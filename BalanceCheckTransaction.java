public class BalanceCheckTransaction extends Transaction {
    public BalanceCheckTransaction(Account account) { super(account); }

    @Override
    public void execute() {
        System.out.println("Current Balance: " + account.getBalance());
    }
}
