import java.util.ArrayList;

public class Bank {
    private ArrayList<Account> accounts = new ArrayList<>();

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public Account findAccount(String phone) {
        for (Account account : accounts) {
            if (account.getPhone().equals(phone)) {
                return account;
            }
        }
        return null;
    }
}
