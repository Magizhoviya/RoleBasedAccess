package RoleExample;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AuthService auth = new AuthService();
        Menu menu = new Menu();

        System.out.println("===== ROLE BASED ACCESS LOGIN =====");

        System.out.print("Username: ");
        String user = sc.nextLine();

        System.out.print("Password: ");
        String pass = sc.nextLine();

        User logged = auth.authenticate(user, pass);

        if (logged != null) {
            System.out.println("Login Success!");
            menu.showMenu(logged);
        } else {
            System.out.println("Invalid credentials!");
        }
    }
}
