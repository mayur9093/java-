package exceptions.ATMmachine;
public class useracc {
    private int userId;
    private String userName;
    private int pin;
    private long balance;
    private int withdrawAmount = 0;
    private int maxAttempts = 3;
    private int attempt = 0;
    private int maxWithdraw = 100000;
    public useracc(int userId, String userName, int pin, long balance) {
        this.userId = userId;
        this.userName = userName;
        this.pin = pin;
        this.balance = balance;
    }
    public int getUserId() {
        return userId;
    }
    public void setUserId(int userId) {
        this.userId = userId;
    }
    public String getUserName() {
        return userName;
    }
    public void setUserName(String userName) {
        this.userName = userName;
    }
    public int getPin() {
        return pin;
    }
    public void setPin(int pin) {
        this.pin = pin;
    }
    public long getBalance() {
        return balance;
    }
    public void setBalance(long balance) {
        this.balance = balance;
    }
    public int getWithdrawAmount() {
        return withdrawAmount;
    }
    public void setWithdrawAmount(int withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
    public int getMaxAttempts() {
        return maxAttempts;
    }
    public void setMaxAttempts(int maxAttempts) {
        this.maxAttempts = maxAttempts;
    }
    public int getAttempt() {
        return attempt;
    }
    public void setAttempt(int attempt) {
        this.attempt = attempt;
    }
    public int getMaxWithdraw() {
        return maxWithdraw;
    }
    public void setMaxWithdraw(int maxWithdraw) {
        this.maxWithdraw = maxWithdraw;
    }
    public void display() {
        System.out.println("User ID: " + userId);
        System.out.println("User Name: " + userName);
        System.out.println("Pin: " + pin);
        System.out.println("Balance: " + balance);
    }
}