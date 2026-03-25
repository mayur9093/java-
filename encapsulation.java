public class encapsulation {
    private double balance;
    public void setbalance(double balance){
        if(balance>=0){
            this.balance=balance;
        }
        
    }
    public double getbalance(){
            return balance;
        }
}
