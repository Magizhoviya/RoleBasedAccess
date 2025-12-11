
package RoleExample;

public class AuthService {

    private UserDAO userDAO = new UserDAO();

    public User authenticate(String username, String password) {
        return userDAO.login(username, password);
    }
}
