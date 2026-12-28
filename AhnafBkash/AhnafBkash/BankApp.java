import java.util.Scanner;

public class BankApp {
    private Scanner sc = new Scanner(System.in);
    private Bank bank = new Bank();

    public void start() {
        while (true) {
            System.out.println("\n=== Ahnaf bKash ===");
            System.out.println("1. Create Account");
            System.out.println("2. Login");
            System.out.println("0. Exit");
            String choice = readText("Choose: ");

            if (choice.equals("1")) {
                createAccount();
            } else if (choice.equals("2")) {
                login();
            } else if (choice.equals("0")) {
                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private String readText(String message) {
        System.out.print(message);
        return sc.nextLine().trim();
    }

    private long readAmount() {
        String text = readText("Enter amount: ");
        try {
            long amount = Long.parseLong(text);
            if (amount >= 1) {
                return amount;
            }
        } catch (NumberFormatException e) {
            System.out.println("That is not a valid number.");
        }
        System.out.println("Amount must be 1 or more.");
        return 0;
    }

    private void createAccount() {
        String name = readText("Your name: ");
        String phone = readText("Mobile number: ");

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
        } else if (!phone.matches("01[0-9]{9}")) {
            System.out.println("Invalid mobile number.");
        } else if (bank.findAccount(phone) != null) {
            System.out.println("This number already has an account.");
        } else {
            String pin = readNewPin();
            if (pin != null) {
                bank.addAccount(new Account(name, phone, pin));
                System.out.println("Account created.");
            }
        }
    }

    private String readNewPin() {
        String pin = readText("New 5-digit PIN: ");
        if (!pin.matches("[0-9]{5}")) {
            System.out.println("PIN must be 5 digits.");
            return null;
        }
        if (!pin.equals(readText("Type the PIN again: "))) {
            System.out.println("PINs do not match.");
            return null;
        }
        return pin;
    }

    private boolean askPin(Account account) {
        if (account.checkPin(readText("Enter PIN: "))) {
            return true;
        }
        System.out.println("Wrong PIN.");
        return false;
    }

    private void login() {
        Account account = bank.findAccount(readText("Mobile number: "));
        String pin = readText("PIN: ");

        if (account != null && account.checkPin(pin)) {
            accountMenu(account);
        } else {
            System.out.println("Login failed.");
        }
    }

    private void accountMenu(Account account) {
        System.out.println("\nWelcome, " + account.getName() + "!");

        while (true) {
            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Send Money");
            System.out.println("4. Check Balance");
            System.out.println("5. History");
            System.out.println("6. Change PIN");
            System.out.println("0. Logout");
            String choice = readText("Choose: ");

            if (choice.equals("1")) {
                deposit(account);
            } else if (choice.equals("2")) {
                withdraw(account);
            } else if (choice.equals("3")) {
                sendMoney(account);
            } else if (choice.equals("4")) {
                if (askPin(account)) {
                    System.out.println("Balance: " + account.getBalance() + " Tk");
                }
            } else if (choice.equals("5")) {
                if (askPin(account)) {
                    account.showHistory();
                }
            } else if (choice.equals("6")) {
                changePin(account);
            } else if (choice.equals("0")) {
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private void deposit(Account account) {
        long amount = readAmount();
        if (amount > 0 && askPin(account)) {
            account.deposit(amount);
            System.out.println("Deposit successful.");
        }
    }

    private void withdraw(Account account) {
        long amount = readAmount();
        if (amount > 0 && askPin(account)) {
            if (account.withdraw(amount)) {
                System.out.println("Withdraw successful.");
            } else {
                System.out.println("Not enough balance.");
            }
        }
    }

    private void sendMoney(Account account) {
        Account receiver = bank.findAccount(readText("Receiver's number: "));
        if (receiver == null || receiver == account) {
            System.out.println("Invalid receiver.");
            return;
        }
        long amount = readAmount();
        if (amount > 0 && askPin(account)) {
            if (account.sendMoney(receiver, amount)) {
                System.out.println("Money sent.");
            } else {
                System.out.println("Not enough balance.");
            }
        }
    }

    private void changePin(Account account) {
        System.out.println("Enter your old PIN first.");
        if (askPin(account)) {
            String newPin = readNewPin();
            if (newPin != null) {
                if (account.changePin(newPin)) {
                    System.out.println("PIN changed.");
                } else {
                    System.out.println("New PIN must be different.");
                }
            }
        }
    }
}
