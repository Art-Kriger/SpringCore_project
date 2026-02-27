package project.model;

import java.util.List;

//
public class User {
    private final int id;
    private final String login;
    private List<Account> accountList;

    public User(int id, String login, List<Account> accountList) {
        this.id = id;
        this.login = login;
        this.accountList = accountList;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getLogin() {
        return login;
    }

    public List<Account> getAccountList() {
        return accountList;
    }

    public void setAccountList() {}

    public void addAccount(Account account) {
        this.accountList.add(account);
    }

    @Override
    public String toString() {
        return "User{" + "id=" + id + ", login=" + login + ", AccountQuantity=" + accountList.getLast() + '}';
    }
}
