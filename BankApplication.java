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
        String userName = sc.nextLine();
        System.out.println("Enter Account Number");
        long accountNumber = sc.nextLong();
        System.out.println("Enter Account Type");
        String accountType = sc.next();
        sc.nextLine();
        System.out.println("Enter Balance");
        double balance = sc.nextDouble();
        Bank bank1 = new Bank(bankName, userId, userName, accountNumber, accountType, balance);
        int choice =0;
        do{
            System.out.println("1. Display Complete Details \n 2. Deposit Amount \n 3.Withdraw Amount \n 4.Check Balance \n 5. Display Account Summary \n 6. Check Minimum Balance \n 0. Exit");
            choice = sc.nextInt();
            switch(choice){
                case 1:
                   bank1.displayBankDetails();
                   bank1.displayUserDetails();
                   bank1.displayAccountDetails();
                   break;
                case 2:
                    double depositamount = sc.nextDouble();
                    boolean res = bank1.deposit(depositamount);
                    if(res){
                        System.out.println("Amount Deposited Successfully....");
                        System.out.println(" Updated Balance : " + bank1.checkBalance());
                    }
                    else{
                        System.out.println("Invalid Amount");
                    }
                    break;
                case 3:
                    double amount = sc.nextDouble();
                    boolean res1 = bank1.withdraw(amount);
                    if(res1){
                        System.out.println("Amount Withdrawn Successfully...");
                        System.out.println("Balance: "+bank1.checkBalance());

                    } else {
                        System.out.println("Transcation Failed");
                    }
                    break;
                case 4:
                    double res2 = bank1.checkBalance();
                    System.out.println("Your Balance is "+res2);
                        break;
                case 5:
                    String res4 = bank1.createAccountSummary();
                    System.out.println(res4);
                    break;
                case 6:
                     System.out.println("Enter the Minimum Balance: ");
        
                    double minBalance = sc.nextDouble();
                    boolean res5 = bank1.hasMinimumBalance(minBalance);
                     System.out.println(res5);
                     if(res5){
                        System.out.println("Minimum Balance Maintained..");

                     } else {
                        System.out.println("Please Maintain Minimum Balance..");
                     }
                     break;
                case 0:
                    System.out.println("Thank you for using our services...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while(choice!=0);  
        sc.close();
    }
}
