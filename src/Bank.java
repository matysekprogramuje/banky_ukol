import java.util.ArrayList;

public class Bank {
    private int code;
    private String name;
    private ArrayList<bank_account> accounts;


    public Bank(int code, String name) {
        this.code = code;
        this.name = name;
        this.accounts = new ArrayList<>();
    }
    public int getCode() {
        return code;
    }
    public void addAccount(bank_account account) {
        accounts.add(account);
    }
    public double totalBalance() {
        double total = 0;
        for (int i = 0; i < accounts.size(); i++) {
            total += accounts.get(i).getBalance();
        }
        return total;
    }
    public int getClientCount() {
        return accounts.size();
    }

}
