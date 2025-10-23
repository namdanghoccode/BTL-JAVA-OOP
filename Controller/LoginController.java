package Java_project.Controller;

import Java_project.View.*;
import Java_project.Model.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginController {
    private LoginView loginView;
    private UserDAO userDAO;

    public LoginController(LoginView view, UserDAO dao) {
        this.loginView = view;
        this.userDAO = dao;

        // Assign the event handler from the Controller to the View's login button
        this.loginView.addLoginListener(new LoginListener());
    }

    // Inner class to handle the login button click event
    class LoginListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String username = loginView.getUsername();
            String password = loginView.getUserPassword();

            // Call the DAO to check the credentials
            boolean isValid = userDAO.validateUser(username, password);

            // Based on the result, ask the View to display a message
            if (isValid) {
                loginView.showMessage("Login successful!");
                ReceptionController receptionController = new ReceptionController();
                loginView.dispose();
            } else {
                loginView.showMessage("Invalid username or password!");
            }
        }
    }
}