import java.util.ArrayList;

public class Account {
    private String name;
    private String phone;
    private String pin;
    private long balance;
    private ArrayList<String> history = new ArrayList<>();

    public Account(String name, String phone, String pin) {
        this.name = name;
        this.phone = phone;
        this.pin = pin;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public long getBalance() {
        return balance;
    }

    public boolean checkPin(String enteredPin) {
        return pin.equals(enteredPin);
    }

    public boolean changePin(String newPin) {
        if (pin.equals(newPin)) {
            return false;
        }
        pin = newPin;
        return true;
    }

    public void deposit(long amount) {
        balance = balance + amount;
        history.add("Deposit: " + amount + " Tk");
    }

    public boolean withdraw(long amount) {
        if (amount > balance) {
            return false;
        }
        balance = balance - amount;
        history.add("Withdraw: " + amount + " Tk");
        return true;
    }

    public boolean sendMoney(Account receiver, long amount) {
        if (amount > balance) {
            return false;
        }
        balance = balance - amount;
        receiver.balance = receiver.balance + amount;
        history.add("Sent " + amount + " Tk to " + receiver.phone);
        receiver.history.add("Received " + amount + " Tk from " + phone);
        return true;
    }

    public void showHistory() {
        if (history.isEmpty()) {
            System.out.println("No transactions yet.");
        }
        for (String line : history) {
            System.out.println(line);
        }
    }
}
