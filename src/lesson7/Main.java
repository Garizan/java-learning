package lesson7;

public class Main {

    public static void main(String[] args) {
//        User user = new User("John Doe", null, 119);
//        System.out.println(user.toString());

        BankAccount account = new BankAccount(new java.math.BigDecimal("1000.00"));
        System.out.println("Initial balance: $" + account.getBalance());

//        account.deposit(100.00);
//        System.out.println("Balance after deposit: $" + account.getBalance());

        account.withdraw(100.00);
        System.out.println("Balance after withdrawal: $" + account.getBalance());
    }
}
