public class bank_account {
    public Human human;
    public double balance;
    public int bankAccountNum;
    public int bankNum;

    public bank_account(Human name, int bankAccountNum, int bankNumber) {
        this.human = name;
        this.bankNum = bankNumber;
    }

    public void isInDepth() {
        if (balance > 0){
            System.out.println("neni v zadnem dluhu.");
        }
        else{
            System.out.println("je v dluhu!");
        }
    }
    public void addBalance(double amount) {
        balance += amount;
    }
    public void minusBalance(double amount) {
        balance -= amount;
    }
    public double getBalance() {
        return balance;
    }

}
