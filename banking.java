public class banking {
    int accno;
    private int balance;
    banking(int accno){
        this.accno=accno;
    }
    void deposit(int amount){
        if(amount>=0){
            balance+=amount;
        }
    }
    void withdraw(int amount){
        if(amount>=0&&amount<=balance){
            balance-=amount;
        }
        else{
            System.out.println("no sufficient balance");
        }
    }
    void chaeckbalance(){
        System.out.println(balance);
    }
    public static void main(String[] args) {
banking b1= new banking(12345);
b1.chaeckbalance();
b1.withdraw(100);
b1.deposit(100000);
b1.chaeckbalance();
b1.withdraw(1);
b1.chaeckbalance();
    }
}