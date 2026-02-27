package project.сheckers;

import project.model.Account;

import java.util.Map;

public class AccountValidator {
    public static boolean validateAccount(Map<Integer, Account> accountMap, int accountId) {
        if  (accountMap.containsKey(accountId)) {
            return true;
        }
        return false;
    }
}
