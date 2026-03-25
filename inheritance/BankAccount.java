package inheritance;
public class BankAccount {
    int accNo; 
    String holderName; 
    int balance;
    BankAccount(int accNo, String holderName, int balance){
        this.accNo=accNo;
        this.holderName=holderName;
        this.balance=balance;
    }
    void deposit(int amount){
        if(amount>=0){
            balance+=amount;
        }
    }
    void display(){
        System.out.println("Account No: " + accNo + ", Holder Name: " + holderName + ", Balance: " + balance);
    }
}
class SavingsAccount extends BankAccount{
int interestRate;
    SavingsAccount(int interestRate,int accNo,String holderName,int balance){
        super(accNo, holderName, balance);
        this.interestRate=interestRate;
    }
    @Override
    void display(){
        super.display();
        System.out.println("Interest Rate: " + interestRate);
    }
}
class CurrentAccount extends BankAccount{
    int overdraftLimit;
    CurrentAccount(int interestRate,int accNo,String holderName,int balance,int overdraftLimit){
        super(accNo, holderName, balance);
        this.overdraftLimit=overdraftLimit;
    }
    @Override
    void display(){
        super.display();
        System.out.println("Overdraft Limit: " + overdraftLimit);
    }
}