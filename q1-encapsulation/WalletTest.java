public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "5678");

        System.out.println("Valid deposit of 2000: " + ama.deposit(2000));
        System.out.println("Invalid deposit of -50: " + ama.deposit(-50));
        System.out.println("Withdrawal with wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Successful withdrawal of 500: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer of 300 to Kofi: " + ama.transfer(kofi, 300, "1234"));
        System.out.println("Withdrawal of 3000 (more than balance): " + ama.withdraw(3000, "1234"));

        // Add money so that only the daily limit can stop the next withdrawal.
        // Ama has already used 800 of the 5000 limit.
        System.out.println("Deposit of 8000: " + ama.deposit(8000));
        System.out.println("Withdrawal of 4500 (breaks daily limit): " + ama.withdraw(4500, "1234"));

        System.out.println("PIN change: " + ama.changePin("1234", "4321"));
        System.out.println("Withdrawal with old PIN: " + ama.withdraw(10, "1234"));
        System.out.println("Withdrawal with new PIN: " + ama.withdraw(10, "4321"));

        try {
            new MoMoWallet("Yaw Asare", "12345", "1111");
            System.out.println("Invalid phone number was accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println();
        System.out.println(ama);
        System.out.println(kofi);
    }
}





