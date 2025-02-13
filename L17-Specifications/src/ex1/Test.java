package ex1;

public class Test {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(500);
        System.out.println(account.getBalance());
        account.deposit(200);
        System.out.println(account.getBalance());
        account.withdraw(300);
        System.out.println(account.getBalance());
        System.out.println(account.getId());

        BankAccount account1 = new BankAccount(1000);
        System.out.println(account1.getId() + " " + account1.getBalance());
    }
}
