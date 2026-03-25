package copyconstructors;
public class bankaccount {
    private int bankAccNo;
    private long bankBalance;
    private String name;
    private int[] transactions;

    public bankaccount(int bankAccNo, long bankBalance, String name, int[] transactions) {
        this.bankAccNo = bankAccNo;
        this.bankBalance = bankBalance;
        this.name = name;
        this.transactions = transactions.clone();
    }

    public void setaccno(int bankAccNo) {
        if (bankAccNo >= 0) {
            this.bankAccNo = bankAccNo;
        } else {
            System.out.println("Invalid account number");
        }
    }

    public void setbankbalance(long bankBalance) {
        if (bankBalance >= 0) {
            this.bankBalance = bankBalance;
        } else {
            System.out.println("Invalid balance");
        }
    }

    public void setname(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        }
    }

    public void settransactions(int[] transactions) {
        if (transactions != null && transactions.length > 0) {
            this.transactions = transactions.clone();
        }
    }

    public void bankdisplay() {
        System.out.println(this.bankAccNo + " " + this.name + " " + this.bankBalance);
        for (int transaction : this.transactions) {
            System.out.println(transaction);
        }
    }

    public bankaccount(bankaccount other) {
        this.bankAccNo = other.bankAccNo;
        this.name = other.name;
        this.bankBalance = other.bankBalance;
        this.transactions = other.transactions.clone();
    }
}
