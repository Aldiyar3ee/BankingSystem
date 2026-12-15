import java.util.ArrayList;
import java.util.List;

public class Bank {
    private String name;
    private String address;
    private List<Customer> customers = new ArrayList<>();

    public Bank() {
        this("Unnamed Bank", "Unknown");
    }

    public Bank(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public List<Customer> getCustomers() { return customers; }

    public void addCustomer(Customer c) { customers.add(c); }

    public double getTotalDeposits() {
        double total = 0;
        for (Customer c : customers) total += c.getTotalBalance();
        return total;
    }

    public Customer getRichestCustomer() {
        Customer richest = null;
        for (Customer c : customers) {
            if (richest == null || c.getTotalBalance() > richest.getTotalBalance()) richest = c;
        }
        return richest;
    }

    public void printAll() {
        System.out.println("=== " + name + " (" + address + ") ===");
        for (Customer c : customers) {
            System.out.println(c);
            for (BankAccount a : c.getAccounts()) System.out.println("   " + a);
        }
        System.out.println("Total deposits: " + getTotalDeposits());
    }

    @Override
    public String toString() {
        return "Bank{name='" + name + "', address='" + address + "', customers=" + customers.size() + "}";
    }
}
