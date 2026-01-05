package sorokin.school.springcore.services;

import org.springframework.stereotype.Component;
import sorokin.school.springcore.exceptions.*;

import java.util.Scanner;

@Component
public class OperationsConsoleListener {

    private final UserService userService;
    private final AccountService accountService;

    public OperationsConsoleListener(UserService userService, AccountService accountService) {
        this.userService = userService;
        this.accountService = accountService;
    }

    public void userMenu() {
        System.out.println("""
                Please choose one of operation type:
                1. USER_CREATE
                2. SHOW_ALL_USERS
                3. ACCOUNT_CREATE
                4. ACCOUNT_WITHDRAW
                5. ACCOUNT_DEPOSIT
                6. ACCOUNT_TRANSFER
                7. ACCOUNT_CLOSE
                8. EXIT
                """);
        System.out.println("Enter the digit of operation type ");
        Scanner sc = new Scanner(System.in);
        int menuItem = sc.nextInt();
        switch (menuItem) {
            case 1 -> {
                try {
                    userService.createUser();
                } catch (UserIsAlreadyExistsException e) {
                    System.out.println(e.getMessage());
                }
            }
            case 2 -> System.out.println(userService.getUsers());
            case 3 -> {
                try {
                    accountService.createAccount();
                } catch (UserDoesntExistsException | NotDigitException e) {
                    System.out.println(e.getMessage());
                }
            }
            case 4 -> {
                try {
                    accountService.accountWithdraw();
                } catch (AccountDoesntExistsException | NotDigitException e) {
                    System.out.println(e.getMessage());
                }
            }
            case 5 -> {
                try {
                    accountService.doAccountDeposit();
                } catch (AccountDoesntExistsException | NotDigitException e) {
                    System.out.println(e.getMessage());
                }
            }
            case 6 -> {
                try {
                    accountService.accountTransfer();
                } catch (AccountDoesntExistsException | UnsufficientMoneyAmountException e) {
                    System.out.println(e.getMessage());
                }
            }
            case 7 -> {
                try {
                    accountService.closeAccount();
                } catch (AccountDoesntExistsException e) {
                    System.out.println(e.getMessage());
                }
            }
            case 8 -> {
                System.out.println("Завершение работы программы");
                System.exit(0);
            }
        }
    }
}

