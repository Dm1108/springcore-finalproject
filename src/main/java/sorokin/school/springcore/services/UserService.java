package sorokin.school.springcore.services;

import org.springframework.stereotype.Service;
import sorokin.school.springcore.exceptions.UserIsAlreadyExistsException;
import sorokin.school.springcore.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@Service
public class UserService {

    private User user;
    private List<User> users = new ArrayList<>();
    private static long user_count = 0;
    private final Scanner sc = new Scanner(System.in);


    public List<User> getUsers() {
        return users;
    }

    public void createUser() throws UserIsAlreadyExistsException {
        System.out.println("Enter user login:");
        String userLogin = sc.nextLine();
        if (!users.isEmpty()) {
            for (User user : users) {
                if (userLogin.equals(user.getLogin())) {
                    throw new UserIsAlreadyExistsException("User is already exists");
                }
            }
        }
        user = new User(++user_count, userLogin, new ArrayList<>());
        users.add(user);
        System.out.println("User created: " + user);
    }
}

