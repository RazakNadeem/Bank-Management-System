public class Bank {
    String bankName;
    int userId;
    String userName;
    long accountNumber;
    String accountType;
    double balance;
    double minimumBalance;

    Bank(String bankName, int userId, String userName, long accountNumber, String accountType, double balance) {
        this.bankName = bankName;
        this.userId = userId;
        this.userName = userName;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
    }

    void displayBankDetails() {
        System.out.println("Bank Name: " + bankName);
    }

    void displayUserDetails() {
        System.out.println("UserId: " + userId);
        System.out.println("User Name: " + userName);
    }

    void displayAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: " + balance);
    }

    String createAccountSummary() {

        return "Bank Name : " + bankName
                + "\nUsername : " + userName
                + "\nAccount Number : " + accountNumber
                + "\nAccount Type : " + accountType
                + "\nBalance : " + balance;
    }

    boolean hasMinimumBalance(double minimumBalance) {
        this.minimumBalance= minimumBalance;
        boolean res = false;
        if (balance >= minimumBalance) {
            res = true;
        }
        return res;
    }
    boolean deposit(double amount){
        if(amount > 0){
            balance += amount;
            return true;
        }
        else{
            return false;
        }
    }
    boolean withdraw(double amount){
        if(amount > 0 && balance > minimumBalance){
            balance-=amount;
            return true;
        } else {
            return false;
        }

    }
    double checkBalance(){
        return balance;
    }
    boolean matchesAccountNumber(long searchAccountNumber){
        if(this.accountNumber==searchAccountNumber){
            return true;
        }
        else{
            return false;
        }
    }
    void displayCompleteDetails(){
        displayBankDetails();
        displayUserDetails();
        displayAccountDetails();
    }


}
