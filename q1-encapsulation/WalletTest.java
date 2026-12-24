// Name: Agyei Christabel Adwoa
// Student ID: 22444432
// Question: 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");

        System.out.println("Deposit 200: " + ama.deposit(200));
        System.out.println("Deposit -5: " + ama.deposit(-5));
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "5678");

        System.out.println("Wrong PIN: " + ama.withdraw(50, "0000"));
        System.out.println("Withdraw 50: " + ama.withdraw(50, "1234"));
        System.out.println("Send Kofi 30: " + ama.transfer(kofi, 30, "1234"));
        System.out.println("Too much: " + ama.withdraw(1000, "1234"));

        ama.deposit(10000);
        System.out.println("Over daily limit: " + ama.withdraw(6000, "1234"));
        System.out.println("Change PIN: " + ama.changePin("1234", "4321"));

        try {
            new MoMoWallet("Bad Phone", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println(ama);
        System.out.println(kofi);
    }
}