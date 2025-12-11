package RoleExample;

import java.util.List;
import java.util.Scanner;

public class Menu {

    private Scanner sc = new Scanner(System.in);
    private UserDAO userDAO = new UserDAO();

    public void showMenu(User user) {
        while (true) {
            System.out.println("\n------------------------");
            System.out.println("Logged in as: " + user.getRole());
            System.out.println("------------------------");

            switch (user.getRole()) {
                case "Admin":
                    adminMenu();
                    break;

                case "Manager":
                    managerMenu();
                    break;

                case "User":
                    userMenu(user);
                    return;
            }
        }
    }

    // ADMIN MENU
    private void adminMenu() {
        System.out.println("1. Add User");
        System.out.println("2. View All Users");
        System.out.println("3. Update User Role");
        System.out.println("4. Delete User");
        System.out.println("5. Logout");
        System.out.print("Enter choice: ");

        int ch = sc.nextInt();
        sc.nextLine();

        switch (ch) {
            case 1 -> addUser();
            case 2 -> viewUsers();
            case 3 -> updateUserRole();
            case 4 -> deleteUser();
            case 5 -> System.exit(0);
        }
    }

    // MANAGER MENU
    private void managerMenu() {
        System.out.println("1. View Users");
        System.out.println("2. Logout");

        int ch = sc.nextInt();
        sc.nextLine();

        if (ch == 1) viewUsers();
        else System.exit(0);
    }

    // USER MENU
    private void userMenu(User user) {
        System.out.println("\nYOUR PROFILE:");
        System.out.println("ID: " + user.getId());
        System.out.println("Name: " + user.getUsername());
        System.out.println("Role: " + user.getRole());
        System.out.println("Logging out...");
    }

    // FUNCTIONS

    private void addUser() {
        System.out.print("Enter Username: ");
        String u = sc.nextLine();
        System.out.print("Enter Password: ");
        String p = sc.nextLine();
        System.out.print("Enter Role (Admin/Manager/User): ");
        String r = sc.nextLine();

        if (userDAO.addUser(u, p, r))
            System.out.println("User Added Successfully!");
        else
            System.out.println("Error adding user.");
    }

    private void viewUsers() {
        List<User> list = userDAO.getAllUsers();

        System.out.println("\nALL USERS:");
        for (User u : list) {
            System.out.println(u.getId() + " | " + u.getUsername() + " | " + u.getRole());
        }
    }

    private void updateUserRole() {
        System.out.print("Enter User ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Role: ");
        String role = sc.nextLine();

        if (userDAO.updateRole(id, role))
            System.out.println("Role Updated!");
        else
            System.out.println("Failed to update!");
    }

    private void deleteUser() {
        System.out.print("Enter User ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (userDAO.deleteUser(id))
            System.out.println("User Deleted!");
        else
            System.out.println("Failed to delete!");
    }
}
