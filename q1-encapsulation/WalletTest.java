// Name: Bernice Dwamena
// Student ID: 22482791
// Question 1: Encapsulation
void main() {
    MoMoWallet bernice = new MoMoWallet("Bernice Dwamena","0202080626", "1234");

    MoMoWallet ama = new MoMoWallet("Afi", "0554271474", "5678");

    System.out.println("DEPOSIT TESTS");

    System.out.println("Valid deposit: " + bernice.deposit(7000));

    System.out.println("Invalid deposit: " + bernice.deposit(-500));


    System.out.println("\n WITHDRAWAL TESTS");

    System.out.println("Wrong PIN: " +
            bernice.withdraw(500, "9999"));

    System.out.println("Successful withdrawal: " +
            bernice.withdraw(1000, "1234"));

    System.out.println("Insufficient balance: " +
            bernice.withdraw(10000, "1234"));

    System.out.println("\n TRANSFER TEST");

    System.out.println("Transfer successful: " +
            bernice.transfer(ama, 1500, "1234"));
    System.out.println("\n DAILY LIMIT TEST");

    System.out.println("Exceeds daily limit: " +
            bernice.withdraw(3000, "1234"));
    System.out.println("\n Change Pin Test");
    System.out.println("PIN changed: " +
            bernice.changePin("1234", "4321"));

    System.out.println("Old PIN withdrawal: " +
            bernice.withdraw(100, "1234"));

    System.out.println("New PIN withdrawal: " +
            bernice.withdraw(100, "4321"));

    System.out.println("\n INVALID PHONE TEST");

    try {
        MoMoWallet invalid = new MoMoWallet("Test User", "12345","1234");

    } catch (IllegalArgumentException e) {
        System.out.println("Invalid phone caught: " + e.getMessage());
    }
    System.out.println("\n FINAL WALLETS");

    System.out.println(bernice);
    System.out.println(ama);

    
}