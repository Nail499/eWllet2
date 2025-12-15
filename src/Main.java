public class Main {
    public static void main(String[] args) {

    EWallet person = new EWallet("Nail" , "Lenkeran");
    person.getBalance();
    person.deposit(500);
    person.withdraw(500);
    }
}
