package src;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UserManager {
    private List<User<String>> listStudent = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public UserManager(){

    }

    public void addUser() {
        System.out.println("--- Add User ---");
        System.out.print("Enter user ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter user name: ");
        String name = scanner.nextLine();
        User<String> user = new User<>(id, name);
        listStudent.add(user);
        System.out.println("User added successfully!");
    }

    public void showUsers() {
        System.out.println("--- User List ---");
        for (User<String> user : listStudent) {
            System.out.println("ID: " + user.getId() + ", Name: " + user.getName());
        }
    }

    public void deleteUser(){}
}
