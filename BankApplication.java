import java.util.Scanner;

public class BankApplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Bank Name");
        String bankName = sc.nextLine();
        System.out.println("Enter User Id");
        int userId = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter User Name");
        String userName = sc.next();
        System.out.println("Enter Account Number");
        long accountNumber = sc.nextLong();
        System.out.println("Enter Account Type");
        String accountType = sc.next();
        sc.nextLine();
        System.out.println("Enter Balance");
        double balance = sc.nextDouble();
        Bank bank1 = new Bank(bankName, userId, userName, accountNumber, accountType, balance);
        bank1.displayBankDetails();
        bank1.displayUserDetails();
        bank1.displayAccountDetails();
        System.out.println(bank1.createAccountSummary());
        System.out.println("Enter the Minimum Balance: ");
        ;
        double minBalance = sc.nextDouble();
        System.out.println(bank1.hasMinimumBalance(minBalance));
        sc.close();
    }
}
