public class Main {
    public static void main(String[] args) {

        Human zakaznik1 = new Human("Karel", "Novak", 21, 101);
        Human zakaznik2 = new Human("Pavel", "Novacek", 34, 101);
        Human zakaznik3 = new Human("Viktoe", "Dovhanych", 15, 101);

        bank_account bankAcc1 = new bank_account(zakaznik1, 101, 1001);
        bank_account bankAcc2 = new bank_account(zakaznik1, 102, 1001);
        bank_account bankAcc3 = new bank_account(zakaznik2, 103, 1001);
        bank_account bankAcc4 = new bank_account(zakaznik3, 104, 1002);



        Bank bank1 = new Bank(1001, "mBank");
        Bank bank2 = new Bank(1002, "reifka");

        bank1.addAccount(bankAcc1);
        bank1.addAccount(bankAcc2);
        bank1.addAccount(bankAcc3);

        bankAcc1.addBalance(100);
        bankAcc2.minusBalance(3000);
        bankAcc3.addBalance(300);
        bankAcc4.addBalance(1500);

        bankAcc2.isInDepth();
        System.out.println(bankAcc1.getBalance());

        System.out.println(bank1.totalBalance());

        System.out.println(bank1.getClientCount());




    }
}