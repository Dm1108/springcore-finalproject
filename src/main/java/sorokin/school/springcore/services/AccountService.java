package sorokin.school.springcore.services;

import org.springframework.stereotype.Service;
import sorokin.school.springcore.exceptions.AccountDoesntExistsException;
import sorokin.school.springcore.exceptions.NotDigitException;
import sorokin.school.springcore.exceptions.UnsufficientMoneyAmountException;
import sorokin.school.springcore.exceptions.UserDoesntExistsException;
import sorokin.school.springcore.model.Account;
import sorokin.school.springcore.model.AccountProperties;
import sorokin.school.springcore.model.User;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@Service
public class AccountService {

    private Account account;
    private AccountProperties accountProperties;
    private UserService userService;
    private long accountIdCounter;
    private List<Account> accounts = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public AccountService(UserService userService, AccountProperties accountProperties) {
        this.userService = userService;
        this.accountProperties = accountProperties;
    }

    public void createAccount() throws UserDoesntExistsException, NotDigitException {
        System.out.println("Enter user id for which to create an account:");
        if (sc.hasNextLong()) {
            Long userid = sc.nextLong();
            sc.nextLine();
            checkUserId(userid);
            if (!userService.getUsers().isEmpty()) {
                for (User u : userService.getUsers()) {
                    if (u.getId().equals(userid)) {
                        if (u.getAccountList().isEmpty()) {
                            account = new Account(++accountIdCounter, userid, accountProperties.getDefaultAmount());
                            u.getAccountList().add(account);
                            accounts.add(account);
                        } else {
                            account = new Account(++accountIdCounter, userid, BigDecimal.ZERO);
                            u.getAccountList().add(account);
                            accounts.add(account);
                        }
                    }
                    System.out.println("New account created with ID: " + userid + " for user: " + u.getLogin());
                }
            }

        } else {
            sc.nextLine();
            throw new NotDigitException("It's not a digit. Please repeat input a digit");
        }
    }

    public void accountWithdraw() throws AccountDoesntExistsException, NotDigitException {
        System.out.println("Enter account ID to withdraw from: ");
        if (sc.hasNextLong()) {
            Long withdrawAccId = sc.nextLong();
            sc.nextLine();
            checkAccountId(withdrawAccId);
            System.out.println("Enter amount to withdraw: ");
            BigDecimal amount = sc.nextBigDecimal();
            for (Account acc : accounts) {
                if (amount.compareTo(acc.getMoneyAmount()) < 0) {
                    BigDecimal newAmount = acc.subtractFromMoneyAmount(amount);
                    System.out.println("newAmount : " + newAmount);
                    account = new Account(acc.getId(), acc.getUserId(), newAmount);
                    System.out.println("Account with ID " + withdrawAccId + " withdraw money amount " + amount);
                    System.out.println("Total account info: " + acc);

                } else {
                    System.err.println("Error executing command ACCOUNT_WITHDRAW: error = No such money to withdraw " +
                            "from account: id= " + acc.getId() + " moneyAmount = " + acc.getMoneyAmount() +
                            " attemptedWithdraw = " + amount);
                }
            }
        } else {
            sc.nextLine();
            throw new NotDigitException("It's not a digit. Please repeat input a digit");
        }
    }

    public void doAccountDeposit() throws AccountDoesntExistsException, NotDigitException {
        System.out.println("Enter account ID: ");
        if (sc.hasNextLong()) {
            Long accId = sc.nextLong();
            sc.nextLine();
            checkAccountId(accId);
            System.out.println("Enter amount to deposit: ");
            BigDecimal depositAmount = sc.nextBigDecimal();
            for (Account acc : accounts) {
                if (accId.equals(acc.getId())) {
                    BigDecimal moneyAfterDeposit = acc.addMoneyAmount(depositAmount);
                    Account accountAfterDeposit = new Account(acc.getId(), acc.getUserId(), moneyAfterDeposit);
                    System.out.println("Amount " + depositAmount + " deposited to account ID: " + accId);
                }
            }
        } else {
            sc.nextLine();
            throw new NotDigitException("It's not a digit. Please repeat input a digit");
        }
    }

    public void accountTransfer() throws AccountDoesntExistsException, UnsufficientMoneyAmountException {
        System.out.println("Enter source account ID: ");
        Long sourceAccId = sc.nextLong();
        checkAccountId(sourceAccId);
        System.out.println("Enter target account ID: ");
        Long targetAccId = sc.nextLong();
        checkAccountId(targetAccId);
        System.out.println("Enter amount to transfer: ");
        BigDecimal amountToTransfer = sc.nextBigDecimal();
        for (Account acc : accounts) {
            if (sourceAccId.equals(acc.getId())) {
                checkMoneyAmount(sourceAccId, amountToTransfer);
                BigDecimal fromAcc = acc.subtractFromMoneyAmount(amountToTransfer);
                Account fromAccount = new Account(sourceAccId, acc.getUserId(), fromAcc);
            }
            if (targetAccId.equals(acc.getId())) {
                BigDecimal toAcc = acc.addMoneyAmount(amountToTransfer);
                Account toAccount = new Account(targetAccId, acc.getUserId(), toAcc);
            }
        }
        System.out.println("Amount " + amountToTransfer + " transferred from account ID " + sourceAccId +
                " to account ID " + targetAccId);
    }

    public void closeAccount() throws AccountDoesntExistsException {
        System.out.println("Enter account ID to close: ");
        Long accId = sc.nextLong();
        checkAccountId(accId);
        sc.nextLine();
        for (User u : userService.getUsers()) {
            u.getAccountList().removeIf(account -> account.getId().equals(accId));
            System.out.println("Account with ID " + accId + " has been closed");
        }
    }

    private Long checkAccountId(Long accId) throws AccountDoesntExistsException {
        for (Account acc : accounts) {
            if (accId.equals(acc.getId())) {
                return accId;
            }
        }
        throw new AccountDoesntExistsException("Account with ID " + accId + " doesn't exists");
    }

    private Long checkUserId(Long id) throws UserDoesntExistsException {
        for (User u : userService.getUsers()) {
            if (u.getId().equals(id)) {
                return id;
            }
        }
        throw new UserDoesntExistsException("User with ID " + id + " doesn't exists");
    }

    private BigDecimal checkMoneyAmount(Long accId, BigDecimal amount) throws UnsufficientMoneyAmountException {
        for (Account acc : accounts) {
            if (accId.equals(acc.getId())) {
                if (acc.getMoneyAmount().compareTo(amount) > 0) {
                    return amount;
                }
            }
        }
        throw new UnsufficientMoneyAmountException("Unsufficient money amount on account with ID " + accId);
    }

    private Long checkIsNumber(Long number) throws NotDigitException {
        if (sc.hasNextLong()) {
            number = sc.nextLong();
            sc.nextLine();
            return number;
        } else {
            throw new NotDigitException("It's not a digit. Please enter a digit");
        }
    }
}



