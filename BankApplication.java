import java.util.Scanner;

public class BankApplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number of Accounts to Create");
        int numberOfAccounts = sc.nextInt();
        sc.nextLine();
        Bank[] bankAccounts = new Bank[numberOfAccounts];
        for(int i=0;i<numberOfAccounts;i++){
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
        sc.nextLine();
        bankAccounts[i] = new Bank(bankName, userId, userName, accountNumber, accountType, balance);
        }
        int choice =0;
        do{
            System.out.println("1. Display All Account Details \n 2. Deposit Amount \n 3.Withdraw Amount \n 4.Check Balance \n 5. Display Account Summary \n 6. Check Minimum Balance \n 0. Exit");
            choice = sc.nextInt();
            switch(choice){
                case 1:
                    for(int i=0;i<numberOfAccounts;i++){
                        bankAccounts[i].displayCompleteDetails();
                    }
                    break;
                case 2:
                    System.out.println("Enter an account number");
                    long accountNumber = sc.nextLong();
                    Bank selectedAccount = null;
                    for(int i=0;i<numberOfAccounts;i++){
                        if(bankAccounts[i].matchesAccountNumber(accountNumber)){
                            selectedAccount = bankAccounts[i];
                            break;
                        } else {
                            System.out.println("Account Not Found.");
                        }

                    }
                    sc.nextLine();
                    double depositamount = sc.nextDouble();
                    boolean res = selectedAccount.deposit(depositamount);
                    if(res){
                        System.out.println("Amount Deposited Successfully....");
                        System.out.println(" Updated Balance : " + selectedAccount.checkBalance());
                    }
                    else{
                        System.out.println("Invalid Amount");
                    }
                    break;
                case 3:
                    System.out.println("Enter an account number");
                    long withdrawAccountNumber = sc.nextLong();
                    Bank withdrawAccount = null;
                    for(int i=0;i<numberOfAccounts;i++){
                        if(bankAccounts[i].matchesAccountNumber(withdrawAccountNumber)){
                            withdrawAccount = bankAccounts[i];
                            break;
                        } else {
                            System.out.println("Account Not Found.");
                        }

                    }
                    sc.nextLine();
                    double amount = sc.nextDouble();
                    boolean res1 = withdrawAccount.withdraw(amount);
                    if(res1){
                        System.out.println("Amount Withdrawn Successfully...");
                        System.out.println("Balance: "+withdrawAccount.checkBalance());

                    } else {
                        System.out.println("Transcation Failed");
                    }
                    break;
                case 4:
                    System.out.println("Enter an account number");
                    long balanceAccountNumber = sc.nextLong();
                    Bank balanceAccount = null;
                    for(int i=0;i<numberOfAccounts;i++){
                        if(bankAccounts[i].matchesAccountNumber(balanceAccountNumber)){
                            balanceAccount = bankAccounts[i];
                            break;
                        } else {
                            System.out.println("Account Not Found.");
                        }

                    }
                    double res2 = balanceAccount.checkBalance();
                    System.out.println("Your Balance is "+res2);
                        break;
                case 5:
                    System.out.println("Enter an account number");
                    long summaryAccountNumber = sc.nextLong();
                    Bank summaryAccount = null;
                    for(int i=0;i<numberOfAccounts;i++){
                        if(bankAccounts[i].matchesAccountNumber(summaryAccountNumber)){
                            summaryAccount = bankAccounts[i];
                            break;
                        } else {
                            System.out.println("Account Not Found.");
                        }

                    }
                    String res4 = summaryAccount.createAccountSummary();
                    System.out.println(res4);
                    break;
                case 6:
                    System.out.println("Enter an account number");
                    long minimumAccountNumber = sc.nextLong();
                    Bank minimumAccount = null;
                    for(int i=0;i<numberOfAccounts;i++){
                        if(bankAccounts[i].matchesAccountNumber(minimumAccountNumber)){
                            minimumAccount = bankAccounts[i];
                            break;
                        } else {
                            System.out.println("Account Not Found.");
                        }

                    }
                    sc.nextLine();
                     System.out.println("Enter the Minimum Balance: ");
        
                    double minBalance = sc.nextDouble();
                    boolean res5 = minimumAccount.hasMinimumBalance(minBalance);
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
