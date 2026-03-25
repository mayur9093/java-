package exceptions.ATMmachine;
import java.util.ArrayList;
import java.util.List;
class InvalidPinException extends Exception {
    InvalidPinException(String message) {
        super(message);
    }
}
class InsufficientBalanceException extends Exception {
    InsufficientBalanceException(String message) {
        super(message);
    }
}
class DailyLimitExceededException extends Exception {
    DailyLimitExceededException(String message) {
        super(message);
    }
}
class AccountBlockedException extends Exception {
    AccountBlockedException(String message) {
        super(message);
    }
}
public class machine {
    private List<useracc> accounts = new ArrayList<>();
    {
        useracc u = new useracc(101, "mayur", 9093, 1001899220);
        useracc u1 = new useracc(102, "Sanath", 2211, 1000000);
        accounts.add(u);
        accounts.add(u1);
    }
    void withdraw(int userId, int pin, int amount) throws DailyLimitExceededException,
            InvalidPinException,
            InsufficientBalanceException,
            AccountBlockedException {
                useracc finduser=null;
                for (useracc u:accounts){
                    if(u.getUserId()==userId){
                        finduser=u;
                    break;
                } 
            }
            if(finduser==null){
                throw new InvalidPinException("user not found");
            }
            if(finduser.getAttempt()>=finduser.getMaxAttempts()){
                throw new AccountBlockedException("AccountBlocked");
            }
            if(finduser.getPin()!=pin){
                finduser.setAttempt(finduser.getAttempt()+1);
                if(finduser.getAttempt()>=finduser.getMaxAttempts()){
                throw new AccountBlockedException("your account has been bolcked");
            }
            throw new InvalidPinException("invalid pin"+(finduser.getMaxAttempts()-finduser.getAttempt()));
        }
        finduser.setAttempt(0);
            if(finduser.getWithdrawAmount()>=finduser.getMaxWithdraw()){
                throw new DailyLimitExceededException("DailyLimitExceeded");
            }
            if(amount>finduser.getBalance()){
                throw new InsufficientBalanceException("InsufficientBalance");
            }
            else{
                finduser.setBalance(finduser.getBalance()-amount);
            }
            finduser.setWithdrawAmount(finduser.getWithdrawAmount()+amount);

        }
        void checkbaance(int userId) {
            useracc finUser=null;
            for (useracc u:accounts){
                if (u.getUserId()==userId) {
                    finUser=u;
                }
            }
            finUser.display();
        }
    }

