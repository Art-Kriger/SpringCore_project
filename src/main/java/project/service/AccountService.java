package project.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import project.AccountProperties;
import project.exceptions.*;
import project.model.User;
import project.сheckers.AccountValidator;
import project.сheckers.MoneyAmountValidator;
import project.сheckers.UserValidator;
import project.model.Account;

import java.util.*;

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
            int userId;
            try {
                userId = scanner.nextInt();
            } catch (InputMismatchException e) {
                throw new InvalidInputException();
            }

            if (!UserValidator.validateUser(userMap, userId)) {
                throw new UserNotFoundException();
            }
            Account account = new Account(this.accountId, userId, accountProperties.getDefaultAmount());
            this.accountMap.put(this.accountId, account);
            this.accountId++;
            userMap.get(userId).getAccountList().add(account);

            System.out.println("ACCOUNT CREATED.\n");
        } catch (UserNotFoundException | NoUsersException | InvalidInputException e) {
            System.out.println(e.getMessage());
        } finally {
            scanner.nextLine();
        }
    }

    public void accountDepositing(Map<Integer, User> userMap) {
        try {
            int accId = 0;
            float money = 0;
            try {
                System.out.print("INTER AccountId:");
                accId = scanner.nextInt();
                if (!AccountValidator.validateAccount(this.accountMap, accId)) {
                    throw new AccountNotFoundException();
                }
                System.out.print("INTER Money:");
                money = scanner.nextFloat();
                if (money <= 0) {
                    throw new MoneyNotPositiveException();
                }

                Account account = this.accountMap.get(accId);
                float currentMoney = account.getMoneyAmount();
                account.setMoneyAmount(currentMoney + money);
                System.out.println("ACCOUNT DEPOSITING COMPLITED.\n");

            } catch (InputMismatchException e) {
                throw new InvalidInputException();
            } catch (AccountNotFoundException e) {
                throw new AccountNotFoundException();
            } catch (MoneyNotPositiveException e) {
                throw new MoneyNotPositiveException();
            } finally {
                scanner.nextLine();
            }
        } catch (AccountNotFoundException | InvalidInputException e) {
            System.out.println(e.getMessage());
        }
    }

    public void accountWithdrawing(Map<Integer, User> userMap) {
        try {
            int accId = 0;
            float money = 0;
            try {
                System.out.print("INTER AccountId:");
                accId = scanner.nextInt();
                if (!AccountValidator.validateAccount(this.accountMap, accId)) {
                    throw new AccountNotFoundException();
                }
                System.out.print("INTER Money:");
                money = scanner.nextFloat();
                if (money <= 0) {
                    throw new MoneyNotPositiveException();
                }
                if (!MoneyAmountValidator.validateMoneyAmount(this.accountMap, accId, money)) {
                    throw new NotEnoughFundsException();
                }

                Account account = this.accountMap.get(accId);
                float currentMoney = account.getMoneyAmount();
                account.setMoneyAmount(currentMoney - money);
                System.out.println("ACCOUNT WITHDRAWING COMPLITED.\n");

            } catch (InputMismatchException e) {
                throw new InvalidInputException();
            } catch (AccountNotFoundException e) {
                throw new AccountNotFoundException();
            } catch (NotEnoughFundsException e) {
                throw new NotEnoughFundsException();
            } catch (MoneyNotPositiveException e) {
                throw new MoneyNotPositiveException();
            } finally {
                scanner.nextLine();
            }
        } catch (AccountNotFoundException | InvalidInputException | NotEnoughFundsException e) {
            System.out.println(e.getMessage());
        }
    }

    public void accountTransfering(Map<Integer, User> userMap) {
        try {
            int fromAccId = 0;
            int toAccId = 0;
            float money = 0;
            try {
                System.out.print("INTER Sender AccountId:");
                fromAccId = scanner.nextInt();
                if (!AccountValidator.validateAccount(this.accountMap, fromAccId)) {
                    throw new AccountNotFoundException();
                }
                System.out.print("INTER Recipient AccountId:");
                toAccId = scanner.nextInt();
                if (!AccountValidator.validateAccount(this.accountMap, toAccId)) {
                    throw new AccountNotFoundException();
                }
                System.out.print("INTER Money:");
                money = scanner.nextFloat();
                if (money <= 0) {
                    throw new MoneyNotPositiveException();
                }
                if (!MoneyAmountValidator.validateMoneyAmount(this.accountMap, fromAccId, money)) {
                    throw new NotEnoughFundsException();
                }

                Account accountSender = this.accountMap.get(fromAccId);
                float currentMoneySender = accountSender.getMoneyAmount();
                accountSender.setMoneyAmount(currentMoneySender - money);

                Account accountRecipient = this.accountMap.get(toAccId);
                float currentMoneyRecipient = accountRecipient.getMoneyAmount();
                accountRecipient.setMoneyAmount(currentMoneyRecipient + (money - money * accountProperties.getDefaultCommission()));

                System.out.println("ACCOUNT TRANSFERING COMPLITED.\n");

            } catch (InputMismatchException e) {
                throw new InvalidInputException();
            } catch (AccountNotFoundException e) {
                throw new AccountNotFoundException();
            } catch (NotEnoughFundsException e) {
                throw new NotEnoughFundsException();
            } catch (MoneyNotPositiveException e) {
                throw new MoneyNotPositiveException();
            } finally {
                scanner.nextLine();
            }
        } catch (AccountNotFoundException | InvalidInputException | NotEnoughFundsException e) {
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
