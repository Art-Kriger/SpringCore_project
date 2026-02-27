package project.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;
import project.AccountProperties;
import project.model.User;
import project.сheckers.UserValidator;
import project.exceptions.NoUsersException;
import project.exceptions.UserNotFoundException;
import project.model.Account;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

@Component
public class AccountService {
    private Scanner scanner;
    private Map<Integer, Account> accountMap = new HashMap<>();
    private int accountId = 1;
    private AccountProperties accountProperties;

    @Autowired
    public AccountService(AccountProperties accountProperties, Scanner scanner) {
        this.accountProperties = accountProperties;
        this.scanner = scanner;
    }

    public void createAccount(Map<Integer, User> userMap, int userId) {
        Account account = new Account(this.accountId, userId, accountProperties.getDefaultAmount());
        this.accountMap.put(this.accountId, account);
        this.accountId++;
        userMap.get(userId).getAccountList().add(account);
    }

    public void createAccount(Map<Integer, User> userMap) {
        try {
            if (userMap.isEmpty()) {
                throw new NoUsersException();
            }

            System.out.print("INTER UserId:");
            int userId =  scanner.nextInt();
            scanner.nextLine();

            if (!UserValidator.validateUser(userMap, userId)) {
                throw new UserNotFoundException();
            }
            Account account = new Account(this.accountId, userId, accountProperties.getDefaultAmount());
            this.accountMap.put(this.accountId, account);
            this.accountId++;
            userMap.get(userId).getAccountList().add(account);

            System.out.println("ACCOUNT CREATED.\n");
        } catch (UserNotFoundException | NoUsersException e) {
            System.out.println(e.getMessage());
        }
    }

    // Getters
    public Map<Integer, Account> getAccountMap() {
        return accountMap;
    }

    public int getAccountId() {
        return accountId;
    }
}
