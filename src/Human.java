public class Human {
    private String name;
    private String surname;
    private int age;

    private int indexBankAcc;



    public Human(String name, String surname, int age, int index) {
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.indexBankAcc = index;
    }

    public String getName() {
        return name;
    }
    public String getSurname() {
        return surname;
    }
    public int getAge() {
        return age;
    }
    public int getIndexBankAcc() {
        return indexBankAcc;
    }

}
