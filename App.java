import src.User;
import src.UserManager;

import java.util.Scanner;


public class App {
    public static void main(String[] args) {

        UserManager userManager = new UserManager();
        Scanner scanner = new Scanner(System.in);

        while (true){
            System.out.println("1: Add User");
            System.out.println("2: Show Users");
            System.out.println("0: Exit");
            System.out.println("Enter your choice: ");
            int choice = scanner.nextInt();
            switch (choice){
                case 1:
                    userManager.addUser();
                    break;
                case 2:
                    userManager.showUsers();
                    break;
                default:
                    System.out.println("Exiting...");
                    System.exit(0);
            }
        }
    }
}
