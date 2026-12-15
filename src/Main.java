public class Main {
    public static void main(String[] args) {
        // 1. Create instances
        Bank bank = new Bank("Steppe Bank", "Almaty");

        Customer alice = new Customer(1, "Alice", "alice@mail.com");
        Customer bob = new Customer(2, "Bob", "bob@mail.com");
        Customer guest = new Customer();          // default constructor

        BankAccount a1 = new BankAccount("KZ001", "Checking", 1500);
        BankAccount a2 = new BankAccount("KZ002", "Savings", 5000);
        BankAccount b1 = new BankAccount("KZ003", "Checking", 3000);

        alice.addAccount(a1);
        alice.addAccount(a2);
        bob.addAccount(b1);

        bank.addCustomer(alice);
        bank.addCustomer(bob);
        bank.addCustomer(guest);

        // 2. Use setters / getters and methods
        guest.setName("Charlie");
        guest.setEmail("charlie@mail.com");
        System.out.println("Renamed guest to: " + guest.getName());

        a1.deposit(500);
        b1.withdraw(10000);          // fails: not enough money
        a2.transferTo(b1, 1000);

        // 3. Output to console
        bank.printAll();

        // 4. Compare objects
        System.out.println("\n=== Comparisons ===");
        if (a1.getBalance() > b1.getBalance())
            System.out.println(a1.getAccountNumber() + " has more money than " + b1.getAccountNumber());
        else if (a1.getBalance() < b1.getBalance())
            System.out.println(b1.getAccountNumber() + " has more money than " + a1.getAccountNumber());
        else
            System.out.println(a1.getAccountNumber() + " and " + b1.getAccountNumber() + " have equal balances");

        System.out.println("Alice vs Bob total: " + alice.getTotalBalance() + " vs " + bob.getTotalBalance());
        System.out.println("Richest customer: " + bank.getRichestCustomer().getName());
        System.out.println("Same object? alice == bob: " + (alice == bob));
    }
}
