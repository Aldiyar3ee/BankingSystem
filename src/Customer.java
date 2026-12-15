import java.util.ArrayList;
import java.util.List;

public class Customer {
    private int id;
    private String name;
    private String email;
    private List<BankAccount> accounts = new ArrayList<>();

    public Customer() {
        this(0, "Unknown", "none");
    }

    public Customer(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public List<BankAccount> getAccounts() { return accounts; }

    public void addAccount(BankAccount account) { accounts.add(account); }

    public double getTotalBalance() {
        double total = 0;
        for (BankAccount a : accounts) total += a.getBalance();
        return total;
    }

    @Override
    public String toString() {
        return "Customer{id=" + id + ", name='" + name + "', email='" + email
                + "', accounts=" + accounts.size() + ", total=" + getTotalBalance() + "}";
    }
}
