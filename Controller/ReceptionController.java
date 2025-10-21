package Java_project.Controller;

import Java_project.Pattern.*;
import Java_project.View.LogoutView;
import Java_project.View.ReceptionView;
import javax.swing.JButton;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ReceptionController {
    private ReceptionView receptionView;
    private LogoutView logoutView;

    public ReceptionController() {
        this.receptionView = new ReceptionView();
        this.logoutView = new LogoutView(this.receptionView.getFrame());
        initListeners();
        this.receptionView.setVisible(true);
    }

    private void initListeners() {
        JButton mainLogoutButton = this.receptionView.getNavigationPanel().getLogoutButton();
        mainLogoutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showLogoutDialog();
            }
        });
    }

    private void showLogoutDialog() {
        LogoutView logoutView = new LogoutView(this.receptionView.getFrame());
        new LogoutController(logoutView, this.receptionView);
        logoutView.setVisible(true);
    }
}
