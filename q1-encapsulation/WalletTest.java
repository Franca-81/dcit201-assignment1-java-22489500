public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Boateng", "0559876543", "4321");

        // Valid and invalid deposits
        System.out.println("Valid deposit (2000): " + ama.deposit(2000.0));
        System.out.println("Invalid deposit (-50): " + ama.deposit(-50.0));

        // Withdrawal with wrong PIN
        System.out.println("Wrong PIN withdrawal: " + ama.withdraw(100.0, "0000"));

        // Successful withdrawal
        System.out.println("Valid withdrawal (300): " + ama.withdraw(300.0, "1234"));

        // Transfer between wallets
        System.out.println("Transfer (500 to Kwame): " + ama.transfer(kwame, 500.0, "1234"));

        // Withdrawal larger than balance
        System.out.println("Over-balance withdrawal (5000): " + ama.withdraw(5000.0, "1234"));

        // Withdrawal breaking daily limit (already used 300 + 500 = 800; +4500 = 5300 > 5000)
        ama.deposit(6000.0);
        System.out.println("Over daily limit withdrawal (4500): " + ama.withdraw(4500.0, "1234"));

        // PIN change
        System.out.println("Change PIN (1234 -> 5678): " + ama.changePin("1234", "5678"));
        System.out.println("Withdraw with new PIN (100): " + ama.withdraw(100.0, "5678"));

        // Invalid phone number caught
        try {
            new MoMoWallet("Kofi Owusu", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone number: " + e.getMessage());
        }

        // Print both wallets at the end
        System.out.println("\nFinal Wallets:");
        System.out.println(ama);
        System.out.println(kwame);
    }
}
