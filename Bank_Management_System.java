// YOu have to complete this complier based project Bank_Management_System
import java.util.Scanner;
class BankAccount{
    private int accountNumber;
    private double balance;
    BankAccount(){
        this.accountNumber=0;
        this.balance=0;
    }
    BankAccount(int accountNumber,double balance){
        this.balance=balance;
        this.accountNumber=accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }
    void deposit(double x){
        System.out.println("Account no: "+getAccountNumber());
        System.out.println("Balance before depost: "+getBalance());
        setBalance(getBalance()+x);
        System.out.println("Balance After depost: "+getBalance());
    }
    void withdraw(double x){
        System.out.println("Account no: "+getAccountNumber());
        if(getBalance()-x<=0 || getBalance()<=0){
            System.out.println("Your account "+getAccountNumber()+" has not Enough balance: "+ getBalance());
            return;
        }
        System.out.println("Balance before Withdrwal: "+getBalance());
        setBalance(getBalance()-x);
        System.out.println("Balance After Withdrwal: "+getBalance());

    }

}
class SavingsAccount extends BankAccount{
    double interestRate;

    SavingsAccount(){
        super(0,0);
    }
    SavingsAccount(int accountNumber, double balance, double interestRate){
        super(accountNumber,balance);
        this.interestRate=interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }
    double annual_Interest(){
        return getInterestRate()*getBalance()/100;
    }
}

public class Bank_Management_System {
    public static void Interface(){
        System.out.println("\t\tMain Menu\n");
        System.out.println("1.\tAdd Customer\n");
        System.out.println("2.\tDelete Customer\n");
        System.out.println("3.\tDisplay Details\n");
        System.out.println("4.\tWithdraw\n");
        System.out.println("5.\tDeposit\n");
        System.out.println("6.\texit\n");
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Interface();
        System.out.println("Enter your choice: ");
        int n=sc.nextInt();
        switch (n) {
            case 1:
                //add code
            case 2:
                //delete code
            case 3:
                // dispaly code
            case 4:
                //withdraw code
            case 5:
                // deposit code
            case 6:
                // exit code
        }






    }
}