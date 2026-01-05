package sorokin.school.springcore;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import sorokin.school.springcore.services.AccountService;
import sorokin.school.springcore.services.OperationsConsoleListener;
import sorokin.school.springcore.services.UserService;

public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfiguration.class);
        UserService userService = context.getBean(UserService.class);
        AccountService accountService = context.getBean(AccountService.class);
        OperationsConsoleListener operationsConsoleListener = context.getBean(OperationsConsoleListener.class);
        while(true){
            operationsConsoleListener.userMenu();
        }
    }
}
